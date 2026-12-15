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
WebUI.waitForPageLoad(30)
WebUI.waitForElementClickable(findTestObject('Object Repository/Page_Andima CRM/input_Email_email'), 30)
WebUI.delay(3)
WebUI.setText(findTestObject('Object Repository/Page_Andima CRM/input_Email_email'), email)
WebUI.setText(findTestObject('Object Repository/Page_Andima CRM/input_Password_password'), password)
WebUI.click(findTestObject('Object Repository/Page_Andima CRM/button_LOGIN'))
if (!WebUI.waitForElementVisible(findTestObject('Object Repository/Page_Andima CRM/dyn_menu', [('menu') : 'My Tasks']), 60, FailureHandling.OPTIONAL)) {
    WebUI.navigateToUrl(url + '/login')
WebUI.waitForPageLoad(30)
WebUI.waitForElementClickable(findTestObject('Object Repository/Page_Andima CRM/input_Email_email'), 30)
WebUI.delay(3)
    WebUI.setText(findTestObject('Object Repository/Page_Andima CRM/input_Email_email'), email)
    WebUI.setText(findTestObject('Object Repository/Page_Andima CRM/input_Password_password'), password)
    WebUI.click(findTestObject('Object Repository/Page_Andima CRM/button_LOGIN'))
    WebUI.waitForElementVisible(findTestObject('Object Repository/Page_Andima CRM/dyn_menu', [('menu') : 'My Tasks']), 90)
}
WebUI.executeJavaScript('''window.__blocked = window.__blocked || [];
if (!window.__qaBlock) {
  window.__qaBlock = true;
  var of = window.fetch;
  window.fetch = function(u, o) {
    var m = ((o && o.method) || (u && u.method) || 'GET').toUpperCase();
    var url = (typeof u === 'string') ? u : (u && u.url);
    if (m !== 'GET' && m !== 'HEAD' && !/auth|login|logout|session|token/i.test(url || '')) {
      window.__blocked.push(m + ' ' + url + ' ' + ((o && typeof o.body === 'string') ? o.body : ''));
      return Promise.resolve(new Response(JSON.stringify({error: 'Penyimpanan diblokir oleh QA (data web tidak diubah)'}), {status: 503, headers: {'Content-Type': 'application/json'}}));
    }
    return of.apply(this, arguments);
  };
  var oo = XMLHttpRequest.prototype.open, os = XMLHttpRequest.prototype.send;
  XMLHttpRequest.prototype.open = function(m, u) { this.__m = m; this.__u = u; return oo.apply(this, arguments); };
  XMLHttpRequest.prototype.send = function(b) {
    if (this.__m && !/GET|HEAD/i.test(this.__m) && !/auth|login|logout|session|token/i.test(this.__u || '')) { window.__blocked.push(this.__m + ' ' + this.__u); return; }
    return os.apply(this, arguments);
  };
}''', null)
WebUI.click(findTestObject('Object Repository/Page_Andima CRM/dyn_button_ByText', [('text') : language]))
WebUI.delay(2)
WebUI.verifyTextPresent(expectedTitle, false, FailureHandling.CONTINUE_ON_FAILURE)
WebUI.takeScreenshot(RunConfiguration.getProjectDir() + '/Screenshots/' + tcId + '_dashboard.png')
WebUI.click(findTestObject('Object Repository/Page_Andima CRM/dyn_menu', [('menu') : 'Tugas Saya']))
WebUI.waitForElementPresent(findTestObject('Object Repository/Page_Andima CRM/button_See more'), 60)
for (String label : untranslated) {
    WebUI.verifyTextNotPresent(label, false, FailureHandling.CONTINUE_ON_FAILURE)
}
WebUI.takeScreenshot(RunConfiguration.getProjectDir() + '/Screenshots/' + tcId + '_mytask.png')
WebUI.click(findTestObject('Object Repository/Page_Andima CRM/dyn_button_ByText', [('text') : 'EN']))
WebUI.closeBrowser()
