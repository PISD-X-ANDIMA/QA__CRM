import com.kms.katalon.core.annotation.TearDown
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

@TearDown(skipped = false)
def tearDown() {
	WebUI.closeBrowser()
}
