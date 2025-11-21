package com.example.mobileimup;

import java.util.ArrayList;
import java.util.List;

public class DisposalData {

    public static List<DisposalLocation> getLocations() {
        List<DisposalLocation> list = new ArrayList<>();

        // Daftar Lokasi Pembuangan/Bank Sampah - KOTA PAREPARE

        list.add(new DisposalLocation(
                "Bank Sampah Induk Kota Parepare",
                "Jl. Jend. Sudirman, Kel. Ujung Baru, Kec. Soreang, Parepare",
                -4.016054,
                119.625592
        ));

        list.add(new DisposalLocation(
                "TPA Bulupatappu",
                "Jl. Bulupatappu, Kel. Lemoe, Kec. Bacukiki, Parepare",
                -4.023301,
                119.641501
        ));

        list.add(new DisposalLocation(
                "Bank Sampah Cempae",
                "Jl. Bau Massepe, Kel. Cempae, Kec. Soreang, Parepare",
                -4.005297,
                119.603298
        ));

        list.add(new DisposalLocation(
                "TPS Lapadde",
                "Jl. Lasinrang, Kel. Lapadde, Kec. Ujung, Parepare",
                -3.987547,
                119.629205
        ));

        list.add(new DisposalLocation(
                "Bank Sampah Lompoe",
                "Jl. Lompoe Tengah, Kel. Lompoe, Kec. Bacukiki Barat, Parepare",
                -4.018812,
                119.630726
        ));

        list.add(new DisposalLocation(
                "TPS Pasar Lakessi",
                "Area Pasar Lakessi, Kel. Lakessi, Kec. Soreang, Parepare",
                -4.016352,
                119.620153
        ));

        return list;
    }
}
