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
WebUI.click(findTestObject('Object Repository/Page_Andima CRM/button_Clear_Company'))
WebUI.sendKeys(findTestObject('Object Repository/Page_Andima CRM/span_Step 1 of 2'), Keys.chord(Keys.ESCAPE), FailureHandling.OPTIONAL)
WebUI.delay(1)
WebUI.verifyElementText(findTestObject('Object Repository/Page_Andima CRM/button_input-customer'), 'Select company...', FailureHandling.CONTINUE_ON_FAILURE)
WebUI.setText(findTestObject('Object Repository/Page_Andima CRM/dyn_input_ById', [('id') : 'input-cargo']), commodity)
WebUI.setText(findTestObject('Object Repository/Page_Andima CRM/dyn_input_ById', [('id') : 'input-actualPieces']), pieces)
WebUI.setText(findTestObject('Object Repository/Page_Andima CRM/dyn_input_ById', [('id') : 'input-actualGrossWeight']), weight)
WebUI.click(findTestObject('Object Repository/Page_Andima CRM/button_Proceed to Documentation'))
WebUI.verifyTextPresent(expectedMessage, false, FailureHandling.CONTINUE_ON_FAILURE)
WebUI.takeScreenshot(RunConfiguration.getProjectDir() + '/Screenshots/' + tcId + '.png')
WebUI.verifyElementNotPresent(findTestObject('Object Repository/Page_Andima CRM/span_Step 2 of 2'), 3, FailureHandling.CONTINUE_ON_FAILURE)
WebUI.click(findTestObject('Object Repository/Page_Andima CRM/button_OK'), FailureHandling.OPTIONAL)
WebUI.closeBrowser()
