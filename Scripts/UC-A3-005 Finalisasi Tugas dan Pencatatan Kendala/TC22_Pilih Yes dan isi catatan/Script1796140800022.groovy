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

RunConfiguration.setWebDriverPreferencesProperty('args', ['--use-fake-ui-for-media-stream', '--use-fake-device-for-media-stream', '--use-file-for-fake-video-capture=' + RunConfiguration.getProjectDir() + '/Include/files/kamera_uajy.mjpeg'])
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
WebUI.executeJavaScript('''var JOB = arguments[0];
window.__blocked = window.__blocked || [];
if (!window.__qaBlock) {
  window.__qaBlock = true;
  var of = window.fetch;
  window.fetch = function(u, o) {
    var m = ((o && o.method) || (u && u.method) || 'GET').toUpperCase();
    var url = (typeof u === 'string') ? u : (u && u.url);
    var bs = (o && typeof o.body === 'string') ? o.body : '';
    if (m === 'PATCH' && /A3-tasks/.test(url || '') && bs.indexOf('"action":"CLAIM"') >= 0 && bs.indexOf(JOB) >= 0) { window.__blocked.push('ALLOWED CLAIM ' + bs); return of.apply(this, arguments); }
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
}''', [jobNumber])
WebUI.click(findTestObject('Object Repository/Page_Andima CRM/dyn_menu', [('menu') : 'My Tasks']))
WebUI.waitForElementClickable(findTestObject('Object Repository/Page_Andima CRM/dyn_btn_SeeMore_ByJob', [('job') : jobNumber]), 60)
WebUI.disableSmartWait()
WebUI.click(findTestObject('Object Repository/Page_Andima CRM/dyn_btn_SeeMore_ByJob', [('job') : jobNumber]))
WebUI.enableSmartWait()
// Web 13 Des 2026: See more... langsung membuka form Input My Task (tanpa pop-up detail / tombol Lengkapi)
WebUI.waitForElementVisible(findTestObject('Object Repository/Page_Andima CRM/span_Step 1 of 2'), 30)
WebUI.waitForElementPresent(findTestObject('Object Repository/Page_Andima CRM/button_input-customer'), 30)
WebUI.delay(3)
WebUI.executeJavaScript('''var ok = arguments[0], lat = arguments[1], lon = arguments[2];
var g = navigator.geolocation;
g.getCurrentPosition = function(s, e) {
  setTimeout(function() {
    if (ok) { s({coords: {latitude: lat, longitude: lon, accuracy: 10, altitude: null, altitudeAccuracy: null, heading: null, speed: null}, timestamp: Date.now()}); }
    else if (e) { e({code: 1, message: 'User denied Geolocation', PERMISSION_DENIED: 1, POSITION_UNAVAILABLE: 2, TIMEOUT: 3}); }
  }, 300);
};
g.watchPosition = function(s, e) { g.getCurrentPosition(s, e); return 1; };
g.clearWatch = function() {};''', [gpsAllowed, latitude as double, longitude as double])
WebUI.click(findTestObject('Object Repository/Page_Andima CRM/button_Pin Lokasi'))
WebUI.delay(4)
WebUI.setText(findTestObject('Object Repository/Page_Andima CRM/dyn_input_ById', [('id') : 'input-cargo']), commodity)
WebUI.setText(findTestObject('Object Repository/Page_Andima CRM/dyn_input_ById', [('id') : 'input-actualPieces']), pieces)
WebUI.setText(findTestObject('Object Repository/Page_Andima CRM/dyn_input_ById', [('id') : 'input-actualGrossWeight']), weight)
WebUI.click(findTestObject('Object Repository/Page_Andima CRM/button_Proceed to Documentation'))
WebUI.waitForElementPresent(findTestObject('Object Repository/Page_Andima CRM/span_Step 2 of 2'), 20)
for (int i = 1; i <= (photoCount as int); i++) {
    WebUI.click(findTestObject('Object Repository/Page_Andima CRM/button_Take Photo'))
    WebUI.delay(4)
    WebUI.click(findTestObject('Object Repository/Page_Andima CRM/button_Shutter'))
    WebUI.delay(2)
    if (WebUI.waitForElementClickable(findTestObject('Object Repository/Page_Andima CRM/button_Use This Photo'), 2, FailureHandling.OPTIONAL)) {
        WebUI.click(findTestObject('Object Repository/Page_Andima CRM/button_Use This Photo'))
    }
    WebUI.delay(2)
}
String dir = RunConfiguration.getProjectDir() + '/Include/files/'
if (supportingDoc != '') {
    WebUI.uploadFile(findTestObject('Object Repository/Page_Andima CRM/input_Supporting Document_file'), dir + supportingDoc)
    WebUI.delay(2)
}
if (primaryDoc != '') {
    WebUI.uploadFile(findTestObject('Object Repository/Page_Andima CRM/input_Primary Document_file'), dir + primaryDoc)
    WebUI.delay(2)
}
WebUI.click(findTestObject('Object Repository/Page_Andima CRM/dyn_issue_option', [('option') : 'Yes']))
WebUI.setText(findTestObject('Object Repository/Page_Andima CRM/textarea_Issue Notes'), issueNotes)
WebUI.click(findTestObject('Object Repository/Page_Andima CRM/button_Done (Complete Task)'))
WebUI.delay(3)
WebUI.verifyGreaterThan(WebUI.executeJavaScript('return (window.__blocked || []).filter(function(x){return x.indexOf("A3-handover") >= 0;}).length', null), 0, FailureHandling.CONTINUE_ON_FAILURE)
WebUI.takeScreenshot(RunConfiguration.getProjectDir() + '/Screenshots/' + tcId + '.png')
KeywordUtil.markWarning('Status akhir Has Issue tidak diverifikasi karena penyimpanan diblokir (Skipped di dokumen QA)')
WebUI.click(findTestObject('Object Repository/Page_Andima CRM/button_OK'), FailureHandling.OPTIONAL)
WebUI.closeBrowser()
