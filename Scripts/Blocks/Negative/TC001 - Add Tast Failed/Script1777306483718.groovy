import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

Mobile.tap(findTestObject('Main Screen/floatBtn_add'), 0)

Mobile.setText(findTestObject('Add Task/textField_task'), task, 0)

Mobile.tap(findTestObject('Add Task/dropdown_category'), 0)

switch (category) {
    case 'Banking':
        Mobile.tap(findTestObject('Add Task/option_banking'), 0)

        break
    case 'Business':
        Mobile.tap(findTestObject('Add Task/option_business'), 0)

        break
    case 'Insurance':
        Mobile.tap(findTestObject('Add Task/option_insurance'), 0)

        break
    case 'Personal':
        Mobile.tap(findTestObject('Add Task/option_personal'), 0)

        break
    case 'Shopping':
        Mobile.tap(findTestObject('Add Task/option_shopping'), 0)

        break
}

Mobile.tap(findTestObject('Add Task/btn_doneSave'), 0)

// Panggil custom keyword
CustomKeywords.'com.helper.ToastHelper.verifyToastText'('Please add title', 5)

