// 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
package org.p2p.solanaj.utils.bip32.wallet.key;

/**
 * Defines a key with a given public key
 */
public class HdPublicKey extends HdKey {
    private byte[] publicKey;

    public byte[] getPublicKey() {
        return publicKey;
    }

    public void setPublicKey(byte[] publicKey) {
        this.publicKey = publicKey;
    }
}
