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

WebUI.navigateToUrl('https://crosslearnconnect.com/')

WebUI.click(findTestObject('Object Repository/Page_Home - Cross Learn Connect/body_Skip to content  Email  supportcrossle_55c2ce'))

WebUI.click(findTestObject('Object Repository/Page_Home - Cross Learn Connect/span_Courses'))

WebUI.click(findTestObject('Object Repository/Page_All Courses - Cross Learn Connect/span_Read More'))

WebUI.click(findTestObject('Object Repository/Page_Quran Pak - Cross Learn Connect/span_About Us'))

WebUI.setText(findTestObject('Object Repository/Page_About Us - Cross Learn Connect/input__wpforms-27760-field_2'), 'shehrozraza001@gmail.com')

WebUI.click(findTestObject('Object Repository/Page_About Us - Cross Learn Connect/button_Subscribe'))

WebUI.click(findTestObject('Object Repository/Page_About Us - Cross Learn Connect/span_Contact'))

WebUI.setText(findTestObject('Object Repository/Page_Contact - Cross Learn Connect/textarea_land Islands_textarea-688'), 
    'helle')

WebUI.click(findTestObject('Object Repository/Page_Contact - Cross Learn Connect/input_land Islands_wpcf7-form-control wpcf7_4239d7'))

WebUI.setText(findTestObject('Object Repository/Page_Contact - Cross Learn Connect/input_Please fill out this field_your-name'), 
    'Shehroz')

WebUI.setText(findTestObject('Object Repository/Page_Contact - Cross Learn Connect/input_Please fill out this field_your-email'), 
    '')

WebUI.click(findTestObject('Object Repository/Page_Contact - Cross Learn Connect/span_Please fill out this field'))

WebUI.setText(findTestObject('Object Repository/Page_Contact - Cross Learn Connect/input_Please fill out this field_your-email'), 
    'shehrozraza001@gmail.com')

WebUI.selectOptionByValue(findTestObject('Object Repository/Page_Contact - Cross Learn Connect/select_Select SubjectPythonWeb DesigningBio_40e85b'), 
    'Mathematics', true)

WebUI.click(findTestObject('Object Repository/Page_Contact - Cross Learn Connect/form_Select SubjectPythonWeb DesigningBiolo_262bc8'))

WebUI.selectOptionByValue(findTestObject('Object Repository/Page_Contact - Cross Learn Connect/select_Select CountryAfghanistanAlbaniaAlge_c316fc'), 
    'Central African Republic', true)

WebUI.setText(findTestObject('Object Repository/Page_Contact - Cross Learn Connect/input_land Islands_intl_tel-523-cf7it-national'), 
    '1234567890')

WebUI.setText(findTestObject('Object Repository/Page_Contact - Cross Learn Connect/textarea_land Islands_textarea-688'), 
    'hello')

WebUI.click(findTestObject('Object Repository/Page_Contact - Cross Learn Connect/input_land Islands_wpcf7-form-control wpcf7_4239d7'))

