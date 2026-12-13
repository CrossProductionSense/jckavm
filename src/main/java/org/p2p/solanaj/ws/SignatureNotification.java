// 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
package org.p2p.solanaj.ws;

public class SignatureNotification {
    private Object error;

    public SignatureNotification(Object error) {
        this.error = error;
    }

    public Object getError() {
        return error;
    }

    public boolean hasError() {
        return error != null;
    }
}
