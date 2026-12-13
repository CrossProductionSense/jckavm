// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
package org.p2p.solanaj.utils.bip32.wallet.key;

/**
 * Defines a key with a given private key
 */
public class HdPrivateKey extends HdKey {
    private byte[] privateKey;

    public byte[] getPrivateKey() {
        return privateKey;
    }

    public void setPrivateKey(byte[] privateKey) {
        this.privateKey = privateKey;
    }
}
