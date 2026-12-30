package com.acme.shipment;

import com.nimbusds.jose.JOSEException;
import com.nimbusds.jose.JWSAlgorithm;
import com.nimbusds.jose.JWSHeader;
import com.nimbusds.jose.crypto.MACSigner;
import com.nimbusds.jose.crypto.MACVerifier;
import com.nimbusds.jwt.JWTClaimsSet;
import com.nimbusds.jwt.SignedJWT;
import java.security.SecureRandom;
import java.text.ParseException;
import org.springframework.stereotype.Service;

@Service
public class TrackingTokenService {
    private final byte[] key = new byte[32];

    public TrackingTokenService() {
        new SecureRandom().nextBytes(key);
    }

    public String issue(long shipmentId) {
        try {
            SignedJWT jwt = new SignedJWT(new JWSHeader(JWSAlgorithm.HS256),
                    new JWTClaimsSet.Builder().subject(Long.toString(shipmentId)).build());
            jwt.sign(new MACSigner(key));
            return jwt.serialize();
        } catch (JOSEException e) {
            throw new IllegalStateException(e);
        }
    }

    public long verify(String token) {
        try {
            SignedJWT jwt = SignedJWT.parse(token);
            if (!jwt.verify(new MACVerifier(key))) {
                throw new IllegalArgumentException("Bad signature");
            }
            return Long.parseLong(jwt.getJWTClaimsSet().getSubject());
        } catch (JOSEException | ParseException e) {
            throw new IllegalArgumentException("Bad token", e);
        }
    }
}
