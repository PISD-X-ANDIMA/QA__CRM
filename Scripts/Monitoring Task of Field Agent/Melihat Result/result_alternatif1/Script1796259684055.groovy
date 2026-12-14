
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.webui.driver.DriverFactory
import org.openqa.selenium.WebDriver
import org.openqa.selenium.JavascriptExecutor

// ==========================================
// 1. BUKA BROWSER DAN LOGIN
// ==========================================

WebUI.openBrowser('')

WebUI.navigateToUrl(url)

WebUI.waitForPageLoad(30)

WebUI.setText(
    findTestObject('UC2_repo/Page_Andima CRM/input_usernameandima.co.id'),
    email
)

WebUI.setText(
    findTestObject('UC2_repo/Page_Andima CRM/input_'),
    password
)

WebUI.click(
    findTestObject('UC2_repo/Page_Andima CRM/button_LOGIN')
)

WebUI.delay(3)


// ==========================================
// 2. MASUK KE MONITORING TASK OF FIELD AGENT
// ==========================================

WebUI.click(
    findTestObject('UC2_repo/Page_Andima CRM/span_Monitoring Task of Field Agent')
)

WebUI.delay(3)

// Klik menu lagi jika diperlukan sesuai alur sebelumnya
WebUI.click(
    findTestObject('UC2_repo/Page_Andima CRM/span_Monitoring Task of Field Agent')
)

WebUI.waitForPageLoad(30)
WebUI.delay(3)


// ==========================================
// 3. AMBIL INFORMASI HALAMAN
// ==========================================

WebDriver driver = DriverFactory.getWebDriver()

JavascriptExecutor js = (JavascriptExecutor) driver

String currentUrl = WebUI.getUrl()

println('======================================')
println('URL SAAT INI:')
println(currentUrl)
println('======================================')


String pageText = (String) js.executeScript(
    'return document.body.innerText;'
)

println('ISI HALAMAN:')
println(pageText)


// ==========================================
// 4. CEK JUMLAH BARIS TABEL
// ==========================================

def tableInfo = js.executeScript("""
    return {
        tableCount: document.querySelectorAll('table').length,
        rowCount: document.querySelectorAll('table tbody tr').length,
        tableText: document.querySelector('table tbody')?.innerText || 'Tabel tidak ditemukan',
        allRows: Array.from(document.querySelectorAll('table tbody tr'))
            .map((row, index) => ({
                nomor: index + 1,
                text: row.innerText.trim(),
                html: row.outerHTML
            }))
    };
""")

println('======================================')
println('INFORMASI TABEL:')
println('Jumlah tabel: ' + tableInfo.tableCount)
println('Jumlah baris: ' + tableInfo.rowCount)
println('Isi tabel:')
println(tableInfo.tableText)
println('======================================')


// ==========================================
// 5. CEK APAKAH PERUSAHAAN ADA DI TABEL
// ==========================================

def companyInfo = js.executeScript("""
    const target = 'PT Cipta Sarana Transindo';

    const rows = Array.from(
        document.querySelectorAll('table tbody tr')
    );

    return rows
        .filter(row => row.innerText.includes(target))
        .map(row => ({
            text: row.innerText.trim(),
            html: row.outerHTML
        }));
""")

println('======================================')
println('PENCARIAN PT CIPTA SARANA TRANSINDO:')
println(companyInfo)
println('======================================')


if (companyInfo && companyInfo.size() > 0) {
    println('HASIL: Perusahaan ditemukan di dalam tabel.')
} else {
    println('HASIL: Perusahaan tidak ditemukan di dalam tabel.')
}


// ==========================================
// 6. CEK ELEMEN YANG MEMILIKI NAMA PERUSAHAAN
// ==========================================

def companyElements = js.executeScript("""
    const target = 'PT Cipta Sarana Transindo';

    return Array.from(document.querySelectorAll('body *'))
        .filter(el =>
            el.children.length === 0 &&
            el.textContent.trim().includes(target)
        )
        .map(el => ({
            tag: el.tagName,
            text: el.textContent.trim(),
            html: el.outerHTML
        }));
""")

println('======================================')
println('ELEMEN PERUSAHAAN DI HALAMAN:')
println(companyElements)
println('======================================')


// ==========================================
// 7. SELESAI - BROWSER TETAP TERBUKA
// ==========================================

println('PEMERIKSAAN SELESAI')
