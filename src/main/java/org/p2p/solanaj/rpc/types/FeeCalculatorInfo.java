// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
package org.p2p.solanaj.rpc.types;

import com.squareup.moshi.Json;
import lombok.Getter;
import lombok.ToString;

@Getter
@ToString
public class FeeCalculatorInfo extends RpcResultObject {

    @Getter
    @ToString
    public static class Value {

        @Json(name = "feeCalculator")
        private RecentBlockhash.FeeCalculator feeCalculator;
    }

    @Json(name = "value")
    private Value value;
}

