package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CreateDepartmentPage extends BasePage{

    public CreateDepartmentPage(WebDriver driver) {
        super(driver);
    }

    //Locators
    private By addDeptBtn = By.id("addNewDept");
    private By deptCodeInput = By.id("txtDeptCode");
    private By deptNameInput = By.id("txtDeptName");
    private By deptTypeDropdown = By.id("selectDeptType");
    private By deptDivisionDropdown = By.id("selectDeptdivision");
    private By allowPublicTemplate = By.id("chkAllowPublicTemplates");

    public void enterDepartmentCode(String deptcode){
        type(deptCodeInput, deptcode);
    }

    public void enterDepartmentName(String deptName){
        type(deptNameInput, deptName);
    }

    public void selectDepartmentType(String deptType){
        selectByVisibleText(deptTypeDropdown, deptType);
    }

    public void selectDepartmentDivision(String deptDivision){
        selectByVisibleText(deptDivisionDropdown, deptDivision);
    }

    public void clickAddDepartment(){
        click(addDeptBtn);
    }


    //Create Department
    public void createDepartment(String deptCode, String deptName, String deptType , String deptDivision){
        clickAddDepartment();
        enterDepartmentCode(deptCode);
        enterDepartmentName(deptName);
        selectDepartmentType(deptType);
        selectDepartmentDivision(deptDivision);


    }
}
