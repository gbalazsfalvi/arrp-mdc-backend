package hu.balazsfalvi.arrp.mdc.domain.otp.hmac;

import java.math.BigInteger;

public interface OtpToken {
    BigInteger getValue();

    static OtpToken from(BigInteger value) {
        return () -> value;
    }
}
