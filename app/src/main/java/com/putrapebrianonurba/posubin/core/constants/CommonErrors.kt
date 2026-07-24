package com.putrapebrianonurba.posubin.core.constants

enum class CommonError(val message: String) {
    CHOOSE_SKU_BEFORE("Pilih ukuran dulu yuk, sebelum menambahkan ke keranjang. [IO 401]"),
    CHOOSE_QTY_MORE_THAN_ONE("Jumlah barang harus lebih dari 1. [IO 401]"),
    CHOOSE_NOTE_AND_STATUS("Pilih status dan catatan terlebih dahulu. [IO 401]"),
    CHOOSE_ORDERING_AND_HOLDING_COST("Isi terlebih dahulu biaya pemesanan atau biaya penyimpanan. [IO 401]"),
    CHOOSE_SIZE_AND_PRICE("Isi terlebih dahulu ukuran dan harga keramik ya!. [IO 401]"),
    CHOOSE_PRICE("Harga harus berupa angka murni ya, tidak memerlukan comma. [IO 401]"),
    CHOOSE_IMAGE_LESS_THAN_BOUNDS("Maksimal gambar yang dapat diunggah adalah lima gambar. [IO 401]"),
    CHOOSE_FIELD_AND_FILL("Nama keramik dan ukuran harus diisi dan ditambahkan minimal satu buah. [IO 401]"),
    EDITED_MODE("Mode edit stok gudang sedang aktif. [IO 401]"),
    DEFAULT_MODE("Mode edit stok gudang sedang tidak aktif. [IO 401]"),
    SUCCESS_DOWNLOAD_DOCUMENT("Dokumen telah berhasil diunduh. [IO 200]"),
    OPENING_RECEIPT("Gagal membuka surat permintaan. [IO 200]"),
    FILL_ALL_FIELD("Harap mengisi semua field terlebih dahulu [IO 401]"),
    FAILED_UPLOAD("Gagal mengupload gambar, [IO 401]"),
    CHOOSE_STARTDATE_ENDDATE("Pilih rentang waktu terlebih dahulu ya, [IO 401]")

}
