package hu.balazsfalvi.arrp.mdc.domain.adminsession;

import hu.balazsfalvi.arrp.mdc.domain.admin.AdminDao;
import hu.balazsfalvi.arrp.mdc.domain.otp.AdminHotpAuthorizationToken;
import hu.balazsfalvi.arrp.mdc.domain.otp.OtpConfigParameter;
import hu.balazsfalvi.arrp.mdc.domain.otp.OtpService;
import hu.balazsfalvi.arrp.mdc.domain.otp.hmac.OtpCounter;
import hu.balazsfalvi.arrp.mdc.domain.otp.hmac.OtpSpec;
import hu.balazsfalvi.arrp.mdc.domain.otp.hmac.OtpSpecImpl;
import hu.balazsfalvi.arrp.mdc.domain.otp.hmac.OtpToken;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.*;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;

public class ValidateOtpToken {

	private OtpService otpService;
	private OtpConfigParameter otpConfigParameter;
	private AdminSessionDao adminSessionDao;
	private AdminDao adminDao;

	public ValidateOtpToken(OtpService otpService, OtpConfigParameter otpConfigParameter, AdminSessionDao adminSessionDao, AdminDao adminDao) {
		this.otpService = otpService;
		this.otpConfigParameter = otpConfigParameter;
		this.adminSessionDao = adminSessionDao;
		this.adminDao = adminDao;
	}

	// AdminSessionDO kell hogy legyen
	public AdminSessionDO validateOtp(AdminHotpAuthorizationToken authorizationToken, String username) throws IOException {
		var admin = adminDao.getByUsername(username);

		var adminSession = adminSessionDao.get(admin.getId()).orElseThrow();
		//adminSession:  {otpKey: "UVFRUVFRUVE=", counter: 4}
		var key =readJsonFromUrl("https://media.example.com/iamawesome.json");

		//adminSession.setOtpKey((String) key.get("value"));
		adminSession.setOtpKey("SkpKSkpKSko=");
		String adminSessionOtpKey = adminSession.getOtpKey();
		Integer adminSessionOtpCounter =  adminSession.getOtpCounter();
		OtpSpec spec = new OtpSpecImpl(adminSessionOtpKey, adminSessionOtpCounter, otpConfigParameter.getWindowSize(), otpService);

		// Klient request-bol
		OtpToken token = OtpToken.from(authorizationToken.getAuthOtp());

		OtpCounter counter = otpService.verify(token, spec).orElseThrow();
		adminSession.setExpiry(LocalDateTime.now().minusMinutes(10));
		adminSession.setOtpCounter(counter.getValue());
		return adminSession;
	}

	private static String readAll(Reader rd) throws IOException {
		StringBuilder sb = new StringBuilder();
		int cp;
		while ((cp = rd.read()) != -1) {
			sb.append((char) cp);
		}
		return sb.toString();
	}
	public static JSONObject readJsonFromUrl(String url) throws IOException, JSONException {
		InputStream is = new URL(url).openStream();
		try {
			BufferedReader rd = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8));
			String jsonText = readAll(rd);
			JSONObject json = new JSONObject(jsonText);
			return json;
		} finally {
			is.close();
		}
	}

}
