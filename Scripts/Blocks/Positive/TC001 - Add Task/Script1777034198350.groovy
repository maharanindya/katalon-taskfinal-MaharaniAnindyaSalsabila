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
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory as MobileDriverFactory
import io.appium.java_client.android.AndroidDriver as AndroidDriver
import io.appium.java_client.android.nativekey.AndroidKey as AndroidKey
import io.appium.java_client.android.nativekey.KeyEvent as KeyEvent
import org.openqa.selenium.interactions.Actions as Actions

Mobile.tap(findTestObject('Main Screen/floatBtn_add'), 0)

Mobile.setText(findTestObject('Add Task/textField_titleTask'), taskTitle, 0)

Mobile.setText(findTestObject('Add Task/textField_task'), task, 0)

if (date != '') {
    Mobile.tap(findTestObject('Add Task/textField_date'), 0)

    Mobile.tap(findTestObject('Add Task/btn_nextMonth'), 0)

    switch (date) {
        case '1':
            Mobile.tap(findTestObject('Add Task/Dates/datePicker_day 1'), 0)

            break
        case '2':
            Mobile.tap(findTestObject('Add Task/Dates/datePicker_day 2'), 0)

            break
        case '3':
            Mobile.tap(findTestObject('Add Task/Dates/datePicker_day 3'), 0)

            break
        case '4':
            Mobile.tap(findTestObject('Add Task/Dates/datePicker_day 4'), 0)

            break
        case '5':
            Mobile.tap(findTestObject('Add Task/Dates/datePicker_day 5'), 0)

            break
        case '6':
            Mobile.tap(findTestObject('Add Task/Dates/datePicker_day 6'), 0)

            break
        case '7':
            Mobile.tap(findTestObject('Add Task/Dates/datePicker_day 7'), 0)

            break
        case '8':
            Mobile.tap(findTestObject('Add Task/Dates/datePicker_day 8'), 0)

            break
        case '9':
            Mobile.tap(findTestObject('Add Task/Dates/datePicker_day 9'), 0)

            break
        case '10':
            Mobile.tap(findTestObject('Add Task/Dates/datePicker_day 10'), 0)

            break
        case '11':
            Mobile.tap(findTestObject('Add Task/Dates/datePicker_day 11'), 0)

            break
        case '12':
            Mobile.tap(findTestObject('Add Task/Dates/datePicker_day 12'), 0)

            break
        case '13':
            Mobile.tap(findTestObject('Add Task/Dates/datePicker_day 13'), 0)

            break
        case '14':
            Mobile.tap(findTestObject('Add Task/Dates/datePicker_day 14'), 0)

            break
        case '15':
            Mobile.tap(findTestObject('Add Task/Dates/datePicker_day 15'), 0)

            break
        case '16':
            Mobile.tap(findTestObject('Add Task/Dates/datePicker_day 16'), 0)

            break
        case '17':
            Mobile.tap(findTestObject('Add Task/Dates/datePicker_day 17'), 0)

            break
        case '18':
            Mobile.tap(findTestObject('Add Task/Dates/datePicker_day 18'), 0)

            break
        case '19':
            Mobile.tap(findTestObject('Add Task/Dates/datePicker_day 19'), 0)

            break
        case '20':
            Mobile.tap(findTestObject('Add Task/Dates/datePicker_day 20'), 0)

            break
        case '21':
            Mobile.tap(findTestObject('Add Task/Dates/datePicker_day 21'), 0)

            break
        case '22':
            Mobile.tap(findTestObject('Add Task/Dates/datePicker_day 22'), 0)

            break
        case '23':
            Mobile.tap(findTestObject('Add Task/Dates/datePicker_day 23'), 0)

            break
        case '24':
            Mobile.tap(findTestObject('Add Task/Dates/datePicker_day 24'), 0)

            break
        case '25':
            Mobile.tap(findTestObject('Add Task/Dates/datePicker_day 25'), 0)

            break
        case '26':
            Mobile.tap(findTestObject('Add Task/Dates/datePicker_day 26'), 0)

            break
        case '27':
            Mobile.tap(findTestObject('Add Task/Dates/datePicker_day 27'), 0)

            break
        case '28':
            Mobile.tap(findTestObject('Add Task/Dates/datePicker_day 28'), 0)

            break
        case '29':
            Mobile.tap(findTestObject('Add Task/Dates/datePicker_day 29'), 0)

            break
        case '30':
            Mobile.tap(findTestObject('Add Task/Dates/datePicker_day 30'), 0)

            break
        case '31':
            Mobile.tap(findTestObject('Add Task/Dates/datePicker_day 31'), 0)

            break
    }
    
    Mobile.tap(findTestObject('Add Task/btn_OK'), 0)

    Mobile.tap(findTestObject('Add Task/textField_time'), 0)

    Mobile.tap(findTestObject('Add Task/btn_keyboard'), 0)

    def timeHour = Mobile.getText(findTestObject('Add Task/text_timeHourMinute'), 0)

    // Mengambil kendali driver Android agar bisa melakukan perintah tingkat lanjut
    AndroidDriver driver = MobileDriverFactory.getDriver()

    // Menyiapkan 'tangan virtual' (Actions) untuk simulasi interaksi user
    Actions action = new Actions(driver)

    // Mengetik teks secara langsung pada field pertama
    action.sendKeys(timeHours).perform()

    // Menekan tombol TAB di keyboard untuk pindah ke field berikutnya
    driver.pressKey(new KeyEvent(AndroidKey.TAB))

    // Mengetik teks secara langsung di posisi kursor berada tanpa perlu Test Object
    action.sendKeys(timeMinutes).perform()

    Mobile.tap(findTestObject('Add Task/dropdown_ampm'), 0)

    if (ampm == 'am') {
        Mobile.tap(findTestObject('Add Task/option_am'), 0)
    } else {
        Mobile.tap(findTestObject('Add Task/option_pm'), 0)
    }
    
    Mobile.tap(findTestObject('Add Task/btn_OK'), 0)
}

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

switch (taskTitle) {
    case 'Buka rekening':
        Mobile.verifyElementText(findTestObject('Main Screen/verify/text_title1'), taskTitle)

        Mobile.verifyElementText(findTestObject('Main Screen/verify/text_task1'), task)

        Mobile.verifyElementText(findTestObject('Main Screen/verify/text_category1'), category)

        break
    case 'Meeting':
        Mobile.verifyElementText(findTestObject('Main Screen/verify/text_title2'), taskTitle)

        Mobile.verifyElementText(findTestObject('Main Screen/verify/text_task2'), task)

        Mobile.verifyElementText(findTestObject('Main Screen/verify/text_category2'), category)

        break
    case 'Update polis':
        Mobile.verifyElementText(findTestObject('Main Screen/verify/text_title3'), taskTitle)

        Mobile.verifyElementText(findTestObject('Main Screen/verify/text_task3'), task)

        Mobile.verifyElementText(findTestObject('Main Screen/verify/text_category3'), category)

        break
    case 'Makan':
        Mobile.verifyElementText(findTestObject('Main Screen/verify/text_title4'), taskTitle)

        Mobile.verifyElementText(findTestObject('Main Screen/verify/text_task4'), task)

        Mobile.verifyElementText(findTestObject('Main Screen/verify/text_category4'), category)

        break
    case 'War':
        Mobile.verifyElementText(findTestObject('Main Screen/verify/text_title5'), taskTitle)

        Mobile.verifyElementText(findTestObject('Main Screen/verify/text_task5'), task)

        Mobile.verifyElementText(findTestObject('Main Screen/verify/text_category5'), category)

        break
    case 'Belajar':
        Mobile.verifyElementText(findTestObject('Main Screen/verify/text_title6'), taskTitle)

        Mobile.verifyElementText(findTestObject('Main Screen/verify/text_task6'), task)

        Mobile.verifyElementText(findTestObject('Main Screen/verify/text_category6'), category)

        break
}

