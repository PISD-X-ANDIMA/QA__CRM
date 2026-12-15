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
WebUI.click(findTestObject('Object Repository/Page_Andima CRM/dyn_menu', [('menu') : 'Field Reports']))
WebUI.waitForElementPresent(findTestObject('Object Repository/Page_Andima CRM/dyn_text', [('text') : 'List of submitted field reports']), 30)
WebUI.waitForElementPresent(findTestObject('Object Repository/Page_Andima CRM/button_See more'), 60)
WebUI.delay(2)
List jobs = WebUI.executeJavaScript('return Array.from(document.querySelectorAll("tbody tr")).map(function(r){return r.cells.length > 1 ? r.cells[0].innerText.trim() : "";}).filter(function(x){return x;})', null)
String keyword = jobs[rowIndex]
WebUI.setText(findTestObject('Object Repository/Page_Andima CRM/input_Search'), keyword)
WebUI.delay(3)
List result = WebUI.executeJavaScript('return Array.from(document.querySelectorAll("tbody tr")).map(function(r){return r.cells.length > 1 ? r.cells[0].innerText.trim() : "";}).filter(function(x){return x;})', null)
WebUI.verifyGreaterThan(result.size(), 0, FailureHandling.CONTINUE_ON_FAILURE)
for (String job : result) {
    WebUI.verifyMatch(job, '.*' + keyword + '.*', false, FailureHandling.CONTINUE_ON_FAILURE)
}
WebUI.takeScreenshot(RunConfiguration.getProjectDir() + '/Screenshots/' + tcId + '.png')
WebUI.closeBrowser()
