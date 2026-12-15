import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.configuration.RunConfiguration as RunConfiguration
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.util.KeywordUtil as KeywordUtil
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

WebUI.openBrowser('')
WebUI.maximizeWindow()
WebUI.navigateToUrl(url + '/login')
WebUI.setText(findTestObject('Object Repository/Page_Andima CRM/input_Email_email'), email)
WebUI.setText(findTestObject('Object Repository/Page_Andima CRM/input_Password_password'), password)
WebUI.click(findTestObject('Object Repository/Page_Andima CRM/button_LOGIN'))
if (!WebUI.waitForElementVisible(findTestObject('Object Repository/Page_Andima CRM/dyn_menu', [('menu') : 'My Tasks']), 60, FailureHandling.OPTIONAL)) {
    WebUI.navigateToUrl(url + '/login')
    WebUI.setText(findTestObject('Object Repository/Page_Andima CRM/input_Email_email'), email)
    WebUI.setText(findTestObject('Object Repository/Page_Andima CRM/input_Password_password'), password)
    WebUI.click(findTestObject('Object Repository/Page_Andima CRM/button_LOGIN'))
    WebUI.waitForElementVisible(findTestObject('Object Repository/Page_Andima CRM/dyn_menu', [('menu') : 'My Tasks']), 90)
}
WebUI.click(findTestObject('Object Repository/Page_Andima CRM/dyn_menu', [('menu') : 'My Tasks']))
WebUI.waitForElementClickable(findTestObject('Object Repository/Page_Andima CRM/dyn_btn_SeeMore_ByJob', [('job') : jobNumber]), 60)
WebUI.disableSmartWait()
WebUI.click(findTestObject('Object Repository/Page_Andima CRM/dyn_btn_SeeMore_ByJob', [('job') : jobNumber]))
WebUI.enableSmartWait()
// Web 13 Des 2026: See more... langsung membuka form Input My Task (tanpa pop-up detail / tombol Lengkapi)
WebUI.waitForElementVisible(findTestObject('Object Repository/Page_Andima CRM/span_Step 1 of 2'), 30)
WebUI.waitForElementPresent(findTestObject('Object Repository/Page_Andima CRM/button_input-customer'), 30)
WebUI.delay(3)
String originBefore = WebUI.getText(findTestObject('Object Repository/Page_Andima CRM/dyn_field_ById', [('id') : 'input-origin']))
// Origin kini combobox: buka, ketik teks bebas di kotak cari, lalu pilih opsi Use "teks" bila tersedia
WebUI.click(findTestObject('Object Repository/Page_Andima CRM/dyn_field_ById', [('id') : 'input-origin']))
WebUI.setText(findTestObject('Object Repository/Page_Andima CRM/input_Search_Origin'), typedValue.trim())
WebUI.delay(1)
WebUI.takeScreenshot(RunConfiguration.getProjectDir() + '/Screenshots/' + tcId + '_ketik.png')
if (WebUI.waitForElementClickable(findTestObject('Object Repository/Page_Andima CRM/dyn_option_Custom', [('text') : typedValue.trim()]), 3, FailureHandling.OPTIONAL)) {
    WebUI.click(findTestObject('Object Repository/Page_Andima CRM/dyn_option_Custom', [('text') : typedValue.trim()]))
}
WebUI.delay(1)
String originAfter = WebUI.getText(findTestObject('Object Repository/Page_Andima CRM/dyn_field_ById', [('id') : 'input-origin']))
WebUI.verifyMatch(originAfter, originBefore, false, FailureHandling.CONTINUE_ON_FAILURE)
WebUI.verifyElementHasAttribute(findTestObject('Object Repository/Page_Andima CRM/dyn_field_ById', [('id') : 'input-origin']), 'disabled', 5, FailureHandling.CONTINUE_ON_FAILURE)
WebUI.takeScreenshot(RunConfiguration.getProjectDir() + '/Screenshots/' + tcId + '.png')
WebUI.closeBrowser()
