package hu.balazsfalvi.arrp.mdc.springboot.config;

import hu.balazsfalvi.arrp.mdc.domain.admin.AdminDao;
import hu.balazsfalvi.arrp.mdc.domain.admin.AdminSecurityManager;
import hu.balazsfalvi.arrp.mdc.domain.adminsession.AdminSessionDao;
import hu.balazsfalvi.arrp.mdc.domain.adminsession.ValidateOtpToken;
import hu.balazsfalvi.arrp.mdc.domain.bank.BankDao;
import hu.balazsfalvi.arrp.mdc.domain.banlist.BanListDao;
import hu.balazsfalvi.arrp.mdc.domain.cars.CarDao;
import hu.balazsfalvi.arrp.mdc.domain.carshop.CarShopDao;
import hu.balazsfalvi.arrp.mdc.domain.duty.DutyDao;
import hu.balazsfalvi.arrp.mdc.domain.email.adminpassword.SendAdminPassword;
import hu.balazsfalvi.arrp.mdc.domain.email.adminverification.SendAdminVerification;
import hu.balazsfalvi.arrp.mdc.domain.files.FilesDao;
import hu.balazsfalvi.arrp.mdc.domain.intervention.InterventionDao;
import hu.balazsfalvi.arrp.mdc.domain.inventory.InventoryDao;
import hu.balazsfalvi.arrp.mdc.domain.jobgrades.JobGradesDao;
import hu.balazsfalvi.arrp.mdc.domain.jobs.JobDao;
import hu.balazsfalvi.arrp.mdc.domain.otp.DefaultOtpService;
import hu.balazsfalvi.arrp.mdc.domain.otp.OtpConfigParameter;
import hu.balazsfalvi.arrp.mdc.domain.otp.OtpService;
import hu.balazsfalvi.arrp.mdc.domain.otp.RandomSource;
import hu.balazsfalvi.arrp.mdc.domain.trainer.TrainerDao;
import hu.balazsfalvi.arrp.mdc.domain.user.UserDao;
import hu.balazsfalvi.arrp.mdc.repository.admin.AdminDaoImpl;
import hu.balazsfalvi.arrp.mdc.repository.admin.AdminDaoMapper;
import hu.balazsfalvi.arrp.mdc.repository.auth.AdminSessionDaoImpl;
import hu.balazsfalvi.arrp.mdc.repository.auth.AdminSessionDaoMapper;
import hu.balazsfalvi.arrp.mdc.repository.bank.BankDaoImpl;
import hu.balazsfalvi.arrp.mdc.repository.bank.BankDaoMapper;
import hu.balazsfalvi.arrp.mdc.repository.banlist.BanListDaoImpl;
import hu.balazsfalvi.arrp.mdc.repository.banlist.BanListDaoMapper;
import hu.balazsfalvi.arrp.mdc.repository.cars.CarDaoImpl;
import hu.balazsfalvi.arrp.mdc.repository.cars.CarDaoMapper;
import hu.balazsfalvi.arrp.mdc.repository.carshop.CarShopDaoImpl;
import hu.balazsfalvi.arrp.mdc.repository.carshop.CarShopDaoMapper;
import hu.balazsfalvi.arrp.mdc.repository.duty.DutyDaoImpl;
import hu.balazsfalvi.arrp.mdc.repository.duty.DutyDaoMapper;
import hu.balazsfalvi.arrp.mdc.repository.files.FilesDaoImpl;
import hu.balazsfalvi.arrp.mdc.repository.files.FilesDaoMapper;
import hu.balazsfalvi.arrp.mdc.repository.intervention.InterventionDaoImpl;
import hu.balazsfalvi.arrp.mdc.repository.intervention.InterventionDaoMapper;
import hu.balazsfalvi.arrp.mdc.repository.inventory.InventoryDaoImpl;
import hu.balazsfalvi.arrp.mdc.repository.inventory.InventoryDaoMapper;
import hu.balazsfalvi.arrp.mdc.repository.jobgrades.JobGradesDaoImpl;
import hu.balazsfalvi.arrp.mdc.repository.jobgrades.JobGradesDaoMapper;
import hu.balazsfalvi.arrp.mdc.repository.jobs.JobDaoImpl;
import hu.balazsfalvi.arrp.mdc.repository.jobs.JobDaoMapper;
import hu.balazsfalvi.arrp.mdc.repository.trainer.TrainerDaoImpl;
import hu.balazsfalvi.arrp.mdc.repository.trainer.TrainerDaoMapper;
import hu.balazsfalvi.arrp.mdc.repository.user.UserDaoImpl;
import hu.balazsfalvi.arrp.mdc.repository.user.UserDaoMapper;
import hu.balazsfalvi.arrp.mdc.springboot.api.*;
import hu.balazsfalvi.arrp.mdc.springboot.security.AdminAuthenticationManager;
import hu.balazsfalvi.arrp.mdc.springboot.security.AdminAuthenticationManagerImpl;
import hu.balazsfalvi.arrp.mdc.springboot.security.AdminSecurityManagerImpl;
import hu.balazsfalvi.arrp.mdc.springboot.service.admin.AdminService;
import hu.balazsfalvi.arrp.mdc.springboot.service.auth.AuthenticationService;
import hu.balazsfalvi.arrp.mdc.springboot.service.bank.BankService;
import hu.balazsfalvi.arrp.mdc.springboot.service.banlist.BanListService;
import hu.balazsfalvi.arrp.mdc.springboot.service.cars.CarsService;
import hu.balazsfalvi.arrp.mdc.springboot.service.carshop.CarShopService;
import hu.balazsfalvi.arrp.mdc.springboot.service.duty.DutyService;
import hu.balazsfalvi.arrp.mdc.springboot.service.files.FilesService;
import hu.balazsfalvi.arrp.mdc.springboot.service.intervention.InterventionService;
import hu.balazsfalvi.arrp.mdc.springboot.service.inventory.InventoryService;
import hu.balazsfalvi.arrp.mdc.springboot.service.jobgrades.JobGradesService;
import hu.balazsfalvi.arrp.mdc.springboot.service.jobs.JobService;
import hu.balazsfalvi.arrp.mdc.springboot.service.trainer.TrainerService;
import hu.balazsfalvi.arrp.mdc.springboot.service.user.UserService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.web.AuthenticationEntryPoint;

@Configuration
public class ApplicationConfig {

	@Bean
	OtpService otpService(OtpConfigParameter otpConfigParameter) {
		return new DefaultOtpService(otpConfigParameter);
	}

	@Bean
	ValidateOtpToken validateOtpToken(OtpService otpService,
									  OtpConfigParameter otpConfigParameter,
									  AdminSessionDao adminSessionDao,
									  AdminDao adminDao) {
		return new ValidateOtpToken(otpService, otpConfigParameter, adminSessionDao, adminDao);
	}

	@Bean
	public AdminSessionDao adminSessionDao(AdminSessionDaoMapper adminSessionDaoMapper) {
		return new AdminSessionDaoImpl(adminSessionDaoMapper);
	}

	@Bean
	OtpConfigParameter otpConfigParameter() {
		return new OtpConfigParameter()
			.withAlgorithm("HmacSHA1")
			.withLength(8)
			.withWindowSize(10);
	}

	@Bean
	public AuthenticationEntryPoint authenticationEntryPoint() {
		return new DefaultUnauthorizedEntryPoint();
	}

	// Services

	@Bean
	public AdminApiDelegate adminApiDelegate(AdminDao adminDao, AdminAuthenticationManager adminAuthenticationManager, AdminSecurityManager adminSecurityManager, SendAdminPassword sendAdminPassword) {
		return new AdminService(adminDao, adminAuthenticationManager, adminSecurityManager, sendAdminPassword);
	}

	@Bean
	public InterventionApiDelegate interventionApiDelegate(InterventionDao interventionDao) {
		return new InterventionService(interventionDao);
	}

	@Bean
	public FilesApiDelegate filesApiDelegate(FilesDao filesDao) {
		return new FilesService(filesDao);
	}

	@Bean
	public TrainerApiDelegate trainerApiDelegate(TrainerDao trainerDao) {
		return new TrainerService(trainerDao);
	}
	@Bean
	public UserApiDelegate userApiDelegate(UserDao userDao) {
		return new UserService(userDao);
	}

	@Bean
	public BanlistApiDelegate banlistApiDelegate(BanListDao banListDao) {
		return new BanListService(banListDao);
	}

	@Bean
	public JobsApiDelegate jobsApiDelegate(JobDao jobDao) {
		return new JobService(jobDao);
	}

	@Bean
	public AuthApiDelegate authApiDelegate(AdminDao adminDao, SendAdminVerification sendAdminVerification) {
		return new AuthenticationService(adminDao, sendAdminVerification);
	}

	@Bean
	public JobgradesApiDelegate jobgradesApiDelegate(JobGradesDao jobGradesDao) {
		return new JobGradesService(jobGradesDao);
	}

	@Bean
	public CarsApiDelegate carsApiDelegate(CarDao carDao) {
		return new CarsService(carDao);
	}

	@Bean
	public BankApiDelegate bankApiDelegate(BankDao bankDao) {
		return new BankService(bankDao);
	}

	@Bean
	public InventoryApiDelegate inventoryApiDelegate(InventoryDao inventoryDao) {
		return new InventoryService(inventoryDao);
	}

	@Bean
	public CarshopApiDelegate carshopApiDelegate(CarShopDao carShopDao) {
		return new CarShopService(carShopDao);
	}

	@Bean
	public DutyApiDelegate dutyApiDelegate(DutyDao dutyDao) {
		return new DutyService(dutyDao);
	}

	@Bean
	AdminAuthenticationManager adminAuthenticationManager() {
		return new AdminAuthenticationManagerImpl();
	}


	// Dao's


	@Bean
	public AdminDao adminDao(AdminDaoMapper adminDaoMapper, AdminSecurityManager adminSecurityManager) {
		return new AdminDaoImpl(adminDaoMapper, adminSecurityManager);
	}

	@Bean
	public InterventionDao interventionDao(InterventionDaoMapper interventionDaoMapper) {
		return new InterventionDaoImpl(interventionDaoMapper);
	}

	@Bean
	public FilesDao filesDao(FilesDaoMapper filesDaoMapper) {
		return new FilesDaoImpl(filesDaoMapper);
	}

	@Bean
	public TrainerDao trainerDao(TrainerDaoMapper trainerDaoMapper) {
		return new TrainerDaoImpl(trainerDaoMapper);
	}

	@Bean
	public UserDao userDao(UserDaoMapper userDaoMapper) {
		return new UserDaoImpl(userDaoMapper);
	}

	@Bean
	public JobDao jobDao(JobDaoMapper jobDaoMapper) {
		return new JobDaoImpl(jobDaoMapper);
	}

	@Bean
	public BanListDao banListDao(BanListDaoMapper banListDaoMapper) {
		return new BanListDaoImpl(banListDaoMapper);
	}

	@Bean
	public JobGradesDao jobGradesDao(JobGradesDaoMapper jobGradesDaoMapper) {
		return new JobGradesDaoImpl(jobGradesDaoMapper);
	}

	@Bean
	public BankDao bankDao(BankDaoMapper bankDaoMapper) {
		return new BankDaoImpl(bankDaoMapper);
	}

	@Bean
	public CarDao carDao(CarDaoMapper carDaoMapper) {
		return new CarDaoImpl(carDaoMapper);
	}

	@Bean
	public InventoryDao inventoryDao(InventoryDaoMapper inventoryDaoMapper) {
		return new InventoryDaoImpl(inventoryDaoMapper);
	}

	@Bean
	public CarShopDao carShopDao(CarShopDaoMapper carShopDaoMapper) {
		return new CarShopDaoImpl(carShopDaoMapper);
	}

	@Bean
	public DutyDao dutyDao(DutyDaoMapper dutyDaoMapper) {
		return new DutyDaoImpl(dutyDaoMapper);
	}

	// Security

	@Bean
	public AdminSecurityManager adminSecurityManager() {
		return new AdminSecurityManagerImpl(RandomSource.getRandom());
	}
}
