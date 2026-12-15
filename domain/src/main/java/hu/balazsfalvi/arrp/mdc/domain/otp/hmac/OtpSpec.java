package hu.balazsfalvi.arrp.mdc.domain.otp.hmac;

public interface OtpSpec {
	OtpCounter getOtpCounter();
	OtpToken next();
	boolean hasNext();
}