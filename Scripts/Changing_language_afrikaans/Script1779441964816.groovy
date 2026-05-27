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

WebUI.openBrowser('')

WebUI.navigateToUrl('https://afrilexons.africanhg.com/dictionary?lang=xh&mode=native&letter=A&sort=asc')

WebUI.click(findTestObject('language_dropdown_arrow'))

WebUI.click(findTestObject('Afrikaans/afrikaans_option'))

WebUI.verifyElementText(findTestObject('Afrikaans/CurrentAfrikaansNative'), 'Current:\nAfrikaans\n•\nNative')

WebUI.verifyElementText(findTestObject('Afrikaans/title_Afrikaans Dictionary'), 'Afrikaans Dictionary')

//def expectedTitle = 'Afrikaan'
//// Get selected option's label
//String actualTitle = WebUI.getAttribute(findTestObject("Object Repository/Afrikaans/button_Afrikaans_native"), 'Afrikaans')
//
//// In Katalon, to verify by label instead of value:
//String selectedLabel = WebUI.getText(findTestObject("Object Repository/Afrikaans/button_Afrikaans_native"))
//
//// Verification
//if (selectedLabel == expectedTitle) {
//	println "PASS: Dropdown selected label is '$selectedLabel'."
//} else {
//	println "FAIL: Expected '$expectedTitle' but found '$selectedLabel'."
//}
WebUI.closeBrowser()

