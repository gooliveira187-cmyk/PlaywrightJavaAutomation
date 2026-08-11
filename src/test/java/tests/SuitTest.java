package tests;

import org.testng.SkipException;
import org.testng.annotations.Test;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import base.BaseTest;
import pages.AdminPage;
import pages.HomePage;
import pages.LoginPage;


public class SuitTest extends BaseTest {

	
	  @Test
	   public void loginTest() {
		  
		LoginPage loginpage = new LoginPage(page);
		HomePage homepage = new HomePage(page);
		
		test.info("navegando para a Página de Login");
		page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		test.info("Informando Usuário Válido");
		loginpage.addUserName("Admin");
		
		test.info("Informando Senha");
		loginpage.addPassword("admin123");
		
		test.info("Clicando no Botão Login");
		loginpage.clickLoginButton();
		
		test.info("Verificando HomePage");
		homepage.clickTimeLink();
		page.setDefaultTimeout(60000);
		
		test.info("Teste Realizado com sucesso");
		
	  }
	  
	  @Test
	  public void errorLoginTest() {
		  
			LoginPage loginpage = new LoginPage(page);
			
			test.info("navegando para a Página de Login");
			page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
			
			test.info("Informando Usuário inválido");
			loginpage.addUserName("InvalidUser");
			
			test.info("Informando Senha");
			loginpage.addPassword("Erro123");
			
			test.info("Clicando no Botão Login");
			loginpage.clickLoginButton();
			
			test.info("Erro de Credenciais inválidas");
			loginpage.errorInvalidCredential();
			page.setDefaultTimeout(60000);
			
			
		  }
	  
	  
	  	@Test(enabled = false)
	  	public void SkippTest() {
		  
	  		test.skip("Ignorando o Teste");
	  		throw new SkipException("Ignorando o Teste");
			
		  }
	  	
	  	@Test
	  	public void LogoutTest() {
			  
			LoginPage loginpage = new LoginPage(page);
			HomePage homepage = new HomePage(page);
			
			test.info("navegando para a Página de Login");
			page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
			
			test.info("Informando Usuário Válido");
			loginpage.addUserName("Admin");
			
			test.info("Informando Senha");
			loginpage.addPassword("admin123");
			
			test.info("Clicando no Botão Login");
			loginpage.clickLoginButton();
			
			test.info("Verificando HomePage");
			homepage.clickTimeLink();
			page.setDefaultTimeout(60000);
			
			test.info("Clicando no perfil do usuário");
			homepage.buttonProfilePic();
			
			test.info("Exibindo opções no menu de Perfil");
			homepage.menuProfileOptions();
			
			test.info("Clicando no botão logout da HomePage");
			homepage.buttonLogout();
			
			test.info("Usuário deslogado, teste realizado com sucesso");
			page.setDefaultTimeout(60000);
			
		  }
	  	
	  	
	  	
		@Test
	  	public void foundAdminTest() {
			  
			LoginPage loginpage = new LoginPage(page);
			HomePage homepage = new HomePage(page);
			AdminPage adminpage = new AdminPage(page);
			
			test.info("navegando para a Página de Login");
			page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
			
			test.info("Informando Usuário Válido");
			loginpage.addUserName("Admin");
			
			test.info("Informando Senha");
			loginpage.addPassword("admin123");
			
			test.info("Clicando no Botão Login");
			loginpage.clickLoginButton();
		
			test.info("Verificando HomePage");
			homepage.clickTimeLink();
			page.setDefaultTimeout(60000);
			
			test.info("Clicando no Botão Admin");
			homepage.clickAdminButton();
			
			test.info("Verificando AdminPage");
			adminpage.iconSystemUser();
			page.setDefaultTimeout(60000);
			
			test.info("Informando Usuário Administrador");
			adminpage.addAdminUserName("Ranga12");
			
			test.info("Pesquisar Administrador");
			adminpage.clickSearchButton();
			
			test.info("Usuário Encontrado");
			adminpage.iconSystemUser();
			page.setDefaultTimeout(60000);
			
			test.info("Teste Realizado com sucesso");
			
		}
			
			@Test
			public void addAdminNoDataTest() {
				  
				LoginPage loginpage = new LoginPage(page);
				HomePage homepage = new HomePage(page);
				AdminPage adminpage = new AdminPage(page);
				
				test.info("navegando para a Página de Login");
				page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
				
				test.info("Informando Usuário Válido");
				loginpage.addUserName("Admin");
				
				test.info("Informando Senha");
				loginpage.addPassword("admin123");
				
				test.info("Clicando no Botão Login");
				loginpage.clickLoginButton();
			
				test.info("Verificando HomePage");
				homepage.clickTimeLink();
				page.setDefaultTimeout(60000);
				
				test.info("Clicando no Botão Admin");
				homepage.clickAdminButton();
				
				test.info("Verificando AdminPage");
				adminpage.iconSystemUser();
				
				
				test.info("Clicando para adicionar novo usuário");
				adminpage.clickAddUserBtn();
				
				test.info("Opções para adicionar exibidas");
				adminpage.screenAddUser();
				page.setDefaultTimeout(60000);
				
				test.info("Salvando novo usuário sem informações preenchidas");
				adminpage.clickSaveUserBtn();
				
				test.info("Alerta para informar ao usuário os campos obrigatórios pra salvar novo Admin");
				adminpage.msgRequiredTextBox();
				
				
		  }
		
		
			
			

}
