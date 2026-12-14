import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.llm.keyword.LlmKeywords as LLM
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

WebUI.openBrowser(null)

WebUI.navigateToUrl(GlobalVariable.url)

WebUI.setText(findTestObject('UC2_repo/Page_Andima CRM/input_usernameandima.co.id'), GlobalVariable.email)

WebUI.setText(findTestObject('UC2_repo/Page_Andima CRM/input_'), GlobalVariable.password)


WebUI.sendKeys(findTestObject('UC2_repo/Page_Andima CRM/input__1'), Keys.chord(Keys.ENTER))

// Tunggu sampai halaman dashboard selesai dimuat
WebUI.delay(3)

// Pastikan menu Monitoring Task ditemukan
WebUI.waitForElementPresent(
    findTestObject('UC2_repo/Page_Andima CRM/a_Monitoring Task of Field Agent'),
    20
)

// Klik menu Monitoring Task
WebUI.waitForElementClickable(
    findTestObject('UC2_repo/Page_Andima CRM/a_Monitoring Task of Field Agent'),
    10
)

WebUI.click(
    findTestObject('UC2_repo/Page_Andima CRM/a_Monitoring Task of Field Agent')
)

// Tunggu halaman Monitoring Task
WebUI.delay(3)

// Siapkan objek Completed
TestObject completed = findTestObject('UC2_repo/Page_Andima CRM/span_Completed')

// Tunggu elemen terlihat
WebUI.waitForElementVisible(completed, 10)

// Geser halaman ke elemen
WebUI.scrollToElement(completed, 5)
WebUI.delay(1)

// Tunggu elemen dapat diklik
WebUI.waitForElementClickable(completed, 10)

// Klik Completed
WebUI.click(completed)

// Isi Notes
WebUI.setText(
    findTestObject('UC2_repo/Page_Andima CRM/textarea_Type additional notes here if there are'),
    notes
)

// Klik pesan validasi
WebUI.click(
    findTestObject('UC2_repo/Page_Andima CRM/span_Reached maximum limit of 50 words. Cannot a')
)