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

WebUI.navigateToUrl('https://siaktivecrew-maker.github.io/giwangan/#/penjemputan')

WebUI.setText(findTestObject('Object Repository/TS_01 - Web Test/Page_giwangbersih04/input_Nama Lengkap_customerName'), 
    'anas')

WebUI.setText(findTestObject('Object Repository/TS_01 - Web Test/Page_giwangbersih04/input_Nomor WhatsApp_phoneNumber'), 
    '08812345678')

WebUI.click(findTestObject('Object Repository/TS_01 - Web Test/Page_giwangbersih04/html_Giwang Bersih 04_dark'))

WebUI.setText(findTestObject('Object Repository/TS_01 - Web Test/Page_giwangbersih04/input_Perkiraan Berat (kg)_estimatedWeight'), 
    '2.5')

WebUI.click(findTestObject('Object Repository/TS_01 - Web Test/Page_giwangbersih04/div_Gunakan Lokasi Saya_z-0 leaflet-contain_2fca57'))

WebUI.setText(findTestObject('Object Repository/TS_01 - Web Test/Page_giwangbersih04/textarea_Catatan Tambahan_notes'), 
    'j')

WebUI.setText(findTestObject('Object Repository/TS_01 - Web Test/Page_giwangbersih04/textarea_Catatan Tambahan_notes_1'), 
    'ja')

WebUI.setText(findTestObject('Object Repository/TS_01 - Web Test/Page_giwangbersih04/textarea_Catatan Tambahan_notes_2'), 
    'jaw')

WebUI.setText(findTestObject('Object Repository/TS_01 - Web Test/Page_giwangbersih04/textarea_Catatan Tambahan_notes_3'), 
    'jawi')

WebUI.setText(findTestObject('Object Repository/TS_01 - Web Test/Page_giwangbersih04/textarea_Catatan Tambahan_notes_4'), 
    'jawir')

WebUI.closeBrowser()

