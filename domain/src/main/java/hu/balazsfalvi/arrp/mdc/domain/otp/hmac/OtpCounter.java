package hu.balazsfalvi.arrp.mdc.domain.otp.hmac;

public interface OtpCounter {
	Integer getValue();
	OtpCounter next();
	boolean hasNext();

	static OtpCounter fromLongWithLimit(Integer value, int limit) {
		return new OtpCounterImpl(value, limit);
	}
}
