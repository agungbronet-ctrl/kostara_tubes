package com.example.kostara_tubes.data

import com.example.kostara_tubes.model.KamarResponse
import com.example.kostara_tubes.model.LoginModel
import com.example.kostara_tubes.model.PembayaranResponse
import com.example.kostara_tubes.model.PenghuniResponse
import com.example.kostara_tubes.model.RegisterModel
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.POST

interface ApiService {
    @FormUrlEncoded
    @POST("login.php")
    suspend fun loginUser(
        @Field("username") username: String,
        @Field("password") pass: String
    ): LoginModel

    @FormUrlEncoded
    @POST("register.php")
    suspend fun registerUser(
        @Field("nama") nama: String,
        @Field("username") username: String,
        @Field("email") email: String,
        @Field("password") password: String
    ): RegisterModel

    // Endpoint CRUD Kamar
    @POST("tampil_kamar.php")
    suspend fun tampilKamar(): KamarResponse

    @FormUrlEncoded
    @POST("tambah_kamar.php")
    suspend fun tambahKamar(
        @Field("nomor_kamar") nomor_kamar: String,
        @Field("tipe_kamar") tipe_kamar: String,
        @Field("harga_per_bulan") harga_per_bulan: String,
        @Field("fasilitas") fasilitas: String,
        @Field("status_kamar") status_kamar: String
    ): KamarResponse

    @FormUrlEncoded
    @POST("ubah_kamar.php")
    suspend fun ubahKamar(
        @Field("id_kamar") id_kamar: String,
        @Field("nomor_kamar") nomor_kamar: String,
        @Field("tipe_kamar") tipe_kamar: String,
        @Field("harga_per_bulan") harga_per_bulan: String,
        @Field("fasilitas") fasilitas: String,
        @Field("status_kamar") status_kamar: String
    ): KamarResponse

    @FormUrlEncoded
    @POST("hapus_kamar.php")
    suspend fun hapusKamar(
        @Field("id_kamar") id_kamar: String
    ): KamarResponse

    // Endpoint CRUD Penghuni
    @POST("tampil_penghuni.php")
    suspend fun tampilPenghuni(): PenghuniResponse

    @FormUrlEncoded
    @POST("tambah_penghuni.php")
    suspend fun tambahPenghuni(
        @Field("id_kamar") id_kamar: String,
        @Field("nama_penghuni") nama_penghuni: String,
        @Field("no_hp") no_hp: String,
        @Field("email") email: String,
        @Field("alamat_asal") alamat_asal: String,
        @Field("tanggal_masuk") tanggal_masuk: String,
        @Field("status_penghuni") status_penghuni: String
    ): PenghuniResponse

    @FormUrlEncoded
    @POST("ubah_penghuni.php")
    suspend fun ubahPenghuni(
        @Field("id_penghuni") id_penghuni: String,
        @Field("id_kamar") id_kamar: String,
        @Field("nama_penghuni") nama_penghuni: String,
        @Field("no_hp") no_hp: String,
        @Field("email") email: String,
        @Field("alamat_asal") alamat_asal: String,
        @Field("tanggal_masuk") tanggal_masuk: String,
        @Field("status_penghuni") status_penghuni: String
    ): PenghuniResponse

    @FormUrlEncoded
    @POST("hapus_penghuni.php")
    suspend fun hapusPenghuni(
        @Field("id_penghuni") id_penghuni: String
    ): PenghuniResponse

    // Endpoint CRUD Pembayaran
    @POST("tampil_pembayaran.php")
    suspend fun tampilPembayaran(): PembayaranResponse

    @FormUrlEncoded
    @POST("tambah_pembayaran.php")
    suspend fun tambahPembayaran(
        @Field("id_penghuni") id_penghuni: String,
        @Field("tanggal_bayar") tanggal_bayar: String,
        @Field("bulan_bayar") bulan_bayar: String,
        @Field("jumlah_bayar") jumlah_bayar: String,
        @Field("metode_pembayaran") metode_pembayaran: String,
        @Field("status_pembayaran") status_pembayaran: String
    ): PembayaranResponse

    @FormUrlEncoded
    @POST("ubah_pembayaran.php")
    suspend fun ubahPembayaran(
        @Field("id_pembayaran") id_pembayaran: String,
        @Field("id_penghuni") id_penghuni: String,
        @Field("tanggal_bayar") tanggal_bayar: String,
        @Field("bulan_bayar") bulan_bayar: String,
        @Field("jumlah_bayar") jumlah_bayar: String,
        @Field("metode_pembayaran") metode_pembayaran: String,
        @Field("status_pembayaran") status_pembayaran: String
    ): PembayaranResponse

    @FormUrlEncoded
    @POST("hapus_pembayaran.php")
    suspend fun hapusPembayaran(
        @Field("id_pembayaran") id_pembayaran: String
    ): PembayaranResponse
}