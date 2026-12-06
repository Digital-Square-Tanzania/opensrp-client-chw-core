package org.smartregister.chw.core.activity;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.vijay.jsonwizard.constants.JsonFormConstants;
import com.vijay.jsonwizard.domain.Form;

import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
import org.smartregister.chw.core.R;
import org.smartregister.chw.core.contract.CoreAllClientsMemberContract;
import org.smartregister.chw.core.listener.OnClickFloatingMenu;
import org.smartregister.chw.core.utils.CoreConstants;
import org.smartregister.chw.core.utils.CoreJsonFormUtils;
import org.smartregister.chw.core.utils.Utils;
import org.smartregister.commonregistry.CommonPersonObject;
import org.smartregister.commonregistry.CommonPersonObjectClient;
import org.smartregister.family.util.Constants.JSON_FORM_EXTRA;
import org.smartregister.family.util.JsonFormUtils;
import org.smartregister.helper.ImageRenderHelper;
import org.smartregister.opd.activity.BaseOpdFormActivity;
import org.smartregister.opd.utils.OpdConstants;
import org.smartregister.view.customcontrols.CustomFontTextView;

import timber.log.Timber;

import static org.smartregister.chw.core.utils.CoreReferralUtils.getCommonRepository;

public abstract class CoreAllClientsMemberProfileActivity extends CoreFamilyOtherMemberProfileActivity implements OnClickFloatingMenu, CoreAllClientsMemberContract.View {
    private RelativeLayout layoutFamilyHasRow;
    private CustomFontTextView familyHeadTextView;
    private CustomFontTextView careGiverTextView;
    // Cache the toolbar height so we can add status bar insets without compounding.
    private Integer toolbarBaseHeight;

    @Override
    protected void onCreation() {
        setIndependentClient(true);
        setContentView(R.layout.activity_all_clients_member_profile);

        Toolbar toolbar = findViewById(org.smartregister.family.R.id.family_toolbar);
        setSupportActionBar(toolbar);

        ActionBar actionBar = getSupportActionBar();
        if (actionBar != null) {
            actionBar.setDisplayHomeAsUpEnabled(true);
            actionBar.setTitle("");
            // Base toolbar height comes from layout params or the theme action bar size.
            if (toolbarBaseHeight == null) {
                int resolvedHeight = toolbar.getLayoutParams() != null ? toolbar.getLayoutParams().height : 0;
                toolbarBaseHeight = resolvedHeight > 0 ? resolvedHeight : resolveActionBarSize();
            }
            // Apply status bar insets so the toolbar content doesn't overlap system bars.
            ViewCompat.setOnApplyWindowInsetsListener(toolbar, (view, insets) -> {
                int topInset = insets.getInsets(WindowInsetsCompat.Type.statusBars()).top;
                ViewGroup.LayoutParams params = view.getLayoutParams();
                if (params != null) {
                    params.height = toolbarBaseHeight + topInset;
                    view.setLayoutParams(params);
                }
                view.setPadding(view.getPaddingLeft(), topInset, view.getPaddingRight(), view.getPaddingBottom());
                return insets;
            });
            ViewCompat.requestApplyInsets(toolbar);
        }

        appBarLayout = findViewById(org.smartregister.family.R.id.toolbar_appbarlayout);

        imageRenderHelper = new ImageRenderHelper(this);

        initializePresenter();

        setupViews();
    }

    private int resolveActionBarSize() {
        TypedValue typedValue = new TypedValue();
        if (getTheme().resolveAttribute(androidx.appcompat.R.attr.actionBarSize, typedValue, true)) {
            return TypedValue.complexToDimensionPixelSize(typedValue.data, getResources().getDisplayMetrics());
        }
        return getResources().getDimensionPixelSize(androidx.appcompat.R.dimen.abc_action_bar_default_height_material);
    }


    @Override
    public void setFamilyServiceStatus(String status) {
        layoutFamilyHasRow.setVisibility(View.GONE);
    }

    @Override
    protected void setupViews() {
        super.setupViews();
        TextView toolbarTitle = findViewById(R.id.toolbar_title);
        toolbarTitle.setText(getString(R.string.return_to_all_client));
        layoutFamilyHasRow = findViewById(R.id.family_has_row);
        familyHeadTextView = findViewById(R.id.family_head);
        careGiverTextView = findViewById(R.id.primary_caregiver);
    }

    @Override
    protected void onResumption() {
        super.onResumption();
        layoutFamilyHasRow.setVisibility(View.GONE);
    }

    @Override
    public void toggleFamilyHead(boolean show) {
        familyHeadTextView.setVisibility(View.GONE);
    }

    @Override
    public void togglePrimaryCaregiver(boolean show) {
        careGiverTextView.setVisibility(View.GONE);
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        super.onOptionsItemSelected(item);
        int itemId = item.getItemId();
        if (itemId == R.id.action_location_info) {
            CommonPersonObjectClient family = getFamilyRegistrationDetails();
            if (family == null) {
                Toast.makeText(this, R.string.family_details_not_available, Toast.LENGTH_SHORT).show();
                return true;
            }
            JSONObject preFilledForm = CoreJsonFormUtils.getAutoPopulatedJsonEditFormString(
                    CoreConstants.JSON_FORM.getFamilyDetailsRegister(), this,
                    family, Utils.metadata().familyRegister.updateEventType);
            if (preFilledForm != null) startFormActivity(preFilledForm);
            return true;
        }
        return true;
    }


    @Nullable
    protected CommonPersonObjectClient getFamilyRegistrationDetails() {
        if (TextUtils.isEmpty(familyBaseEntityId)) {
            return null;
        }
        final CommonPersonObject personObject = getCommonRepository(Utils.metadata().familyRegister.tableName)
                .findByBaseEntityId(familyBaseEntityId);
        if (personObject == null) {
            return null;
        }
        CommonPersonObjectClient commonPersonObjectClient = new CommonPersonObjectClient(personObject.getCaseId(),
                personObject.getDetails(), "");
        commonPersonObjectClient.setColumnmaps(personObject.getColumnmaps());
        commonPersonObjectClient.setDetails(personObject.getDetails());
        return commonPersonObjectClient;
    }

    @Override
    public void startFormActivity(JSONObject jsonForm) {
        Intent intent = new Intent(this, org.smartregister.family.util.Utils.metadata().familyMemberFormActivity);
        intent.putExtra(OpdConstants.JSON_FORM_EXTRA.JSON, jsonForm.toString());
        Form form = new Form();
        form.setName(getString(R.string.update_client_registration));
        form.setActionBarBackground(R.color.family_actionbar);
        form.setNavigationBackground(R.color.family_navigation);
        form.setHomeAsUpIndicator(R.mipmap.ic_cross_white);
        form.setPreviousLabel(getResources().getString(R.string.back));
        form.setWizard(false);
        intent.putExtra(JsonFormConstants.JSON_FORM_KEY.FORM, form);
        startActivityForResult(intent, JsonFormUtils.REQUEST_CODE_GET_JSON);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode != Activity.RESULT_OK) return;
        try {
            String jsonString = data.getStringExtra(JSON_FORM_EXTRA.JSON);
            JSONObject form = new JSONObject(jsonString);
            if (form.getString(JsonFormUtils.ENCOUNTER_TYPE).equals(Utils.metadata().familyRegister.updateEventType)) {
                getAllClientsMemberPresenter().updateLocationInfo(jsonString, familyBaseEntityId);
            }
        } catch (Exception e) {
            Timber.e(e);
        }
    }

    @Override
    protected void setIndependentClient(boolean isIndependentClient) {
        super.isIndependent = isIndependentClient;
    }

}
