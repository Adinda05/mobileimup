package com.example.mobileimup;   // GANTI sesuai package project-mu

import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class RecyclingActivity extends AppCompatActivity {

    TextView tabOrganik, tabAnorganik, tabB3, tabElektronik, tabCampuran;

    LinearLayout card1, card2, card3;
    TextView txtTitle1, txtDesc1, btnWatch1;
    ImageView imgThumb1;
    TextView txtTitle2, txtDesc2, btnWatch2;
    ImageView imgThumb2;
    TextView txtTitle3, txtDesc3, btnWatch3;
    ImageView imgThumb3;

    // List video untuk kategori sekarang
    List<RecyclingVideo> currentList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // PAKAI NAMA LAYOUT YANG MEMANG ADA
        setContentView(R.layout.activity_guide1);   // kalau layout-mu namanya lain, ganti di sini

        initViews();
        setupTabs();

        // default: Organik
        loadCategoryOrganik();
        setSelectedTab(tabOrganik);
    }

    private void initViews() {
        tabOrganik = findViewById(R.id.tabOrganik);
        tabAnorganik = findViewById(R.id.tabAnorganik);
        tabB3 = findViewById(R.id.tabB3);
        tabElektronik = findViewById(R.id.tabElektronik);
        tabCampuran = findViewById(R.id.tabCampuran);

        card1 = findViewById(R.id.card1);
        card2 = findViewById(R.id.card2);
        card3 = findViewById(R.id.card3);

        txtTitle1 = findViewById(R.id.txtTitle1);
        txtDesc1 = findViewById(R.id.txtDesc1);
        btnWatch1 = findViewById(R.id.btnWatch1);
        imgThumb1 = findViewById(R.id.imgThumb1);

        txtTitle2 = findViewById(R.id.txtTitle2);
        txtDesc2 = findViewById(R.id.txtDesc2);
        btnWatch2 = findViewById(R.id.btnWatch2);
        imgThumb2 = findViewById(R.id.imgThumb2);

        txtTitle3 = findViewById(R.id.txtTitle3);
        txtDesc3 = findViewById(R.id.txtDesc3);
        btnWatch3 = findViewById(R.id.btnWatch3);
        imgThumb3 = findViewById(R.id.imgThumb3);
    }

    private void setupTabs() {
        tabOrganik.setOnClickListener(v -> {
            loadCategoryOrganik();
            setSelectedTab(tabOrganik);
        });

        tabAnorganik.setOnClickListener(v -> {
            loadCategoryAnorganik();
            setSelectedTab(tabAnorganik);
        });

        tabB3.setOnClickListener(v -> {
            loadCategoryB3();
            setSelectedTab(tabB3);
        });

        tabElektronik.setOnClickListener(v -> {
            loadCategoryElektronik();
            setSelectedTab(tabElektronik);
        });

        tabCampuran.setOnClickListener(v -> {
            loadCategoryCampuran();
            setSelectedTab(tabCampuran);
        });
    }

    private void setSelectedTab(TextView selected) {
        // reset semua
        TextView[] allTabs = {tabOrganik, tabAnorganik, tabB3, tabElektronik, tabCampuran};
        for (TextView tv : allTabs) {
            tv.setBackgroundResource(R.drawable.bg_tab_unselected);
            tv.setTextColor(getResources().getColor(R.color.ecoGreen));
        }
        // set yang aktif
        selected.setBackgroundResource(R.drawable.bg_tab_selected);
        selected.setTextColor(Color.WHITE);
    }

    private void loadCategoryOrganik() {
        currentList.clear();
        currentList.add(new RecyclingVideo(
                "Pengelolahan Sampah Organik",
                "Sampah organik merupakan sampah hasil kegiatan rumah tangga yang berasal dari sisa makhluk hidup yang mudah terurai. Sampah organik perlu dilakukan pengolahan, apabila tidak dilakukan pengolahan akan menyebabkan berbagai dampak seperti penumpukan sampah, tempat perkembangbiakan vektor penyakit, banjir, pemanasan global hingga perubahan iklim",
                "https://youtu.be/WI4pRrTDhUs?si=WZmgfrzm9m_LvQcd",
                R.drawable.ic_launcher_foreground
        ));

        currentList.add(new RecyclingVideo(
                "Manfaat Sampah Organik",
                "Sampah Organik ternyata bisa menjadi masalah besar loh! Apalagi kalau sudah menumpuk dan tak terkendali.  Padahal kan, dia sampah yang biasa kita temukan sehari-hari. Kok bisa yah? Coba yuk kita simak nih beberapa fakta yang ternyata bisa dihasilkan dari sampah-sampah organik.",
                "https://youtu.be/JqNjPnsYXDY?si=Mr44TVIKjN-Pzh0F",
                R.drawable.ic_launcher_foreground
        ));

        currentList.add(new RecyclingVideo(
                "Bahaya Sampah Organik bagi Kehidupan",
                "Permasalah mengenai sampah seolah tidak ada habisnya. Sampah anorganik memiliki kendala tersendiri untuk di daur ulang karena sifatnya yang sulit untuk terurai. Kini, tahukah kamu bahwa sampah organik seperti sisa makanan juga akan menyebabkan masalah ketika tidak ditangani dengan baik?",
                "https://youtu.be/tnv7DmCDvz4?si=XR6IFxuBuBe4QLlm",
                R.drawable.ic_launcher_foreground
        ));

        bindCards();
    }

    private void loadCategoryAnorganik() {
        currentList.clear();
        currentList.add(new RecyclingVideo(
                "Pemanfaatan Limbah Anorganik",
                " sebagai pupuk kompos untuk menyuburkan tanah, menjadi pakan ternak atau pelet untuk hewan seperti ayam dan ikan, hingga diolah menjadi biogas dan listrik sebagai sumber energi alternatif",
                "https://youtu.be/l4Vpxph7f9A?si=L5kOrTXTG6L0ZlHm",
                R.drawable.ic_launcher_foreground
        ));
        currentList.add(new RecyclingVideo(
                " Daur Ulang Sampah Plastik",
                "pengumpulan, penyortiran berdasarkan jenis material (plastik, kaca, logam), pencucian, penghancuran menjadi serpihan kecil, dan pemrosesan akhir menjadi produk baru melalui peleburan atau kerajinan tangan",
                "https://youtu.be/YGjRvts84QI?si=LQelKFsCXqL5-p1-",
                R.drawable.ic_launcher_foreground
        ));
        currentList.add(new RecyclingVideo(
                " Kreasi Daur Ulang Sampah Plastik",
                "Kreasi daur ulang sampah anorganik dapat mencakup berbagai kerajinan seperti vas bunga dari botol plastik, tas dan dompet dari bungkus plastik, lampu hias dari kaleng bekas, serta dekorasi dari pecahan kaca atau keramik",
                "https://youtu.be/ogE3n_KdYfg?si=IVEjNHjbQwkxCzlM",
                R.drawable.ic_launcher_foreground
        ));
        bindCards();
    }

    private void loadCategoryB3() {
        currentList.clear();
        currentList.add(new RecyclingVideo(
                "Cara Mengelola Limbah B3 Sesuai Aturan KLHK",
                "Pengelolaan limbah B3 sesuai aturan KLHK (Kementerian Lingkungan Hidup dan Kehutanan), diatur terutama oleh Permen LHK No. 6 Tahun 2021, yang mencakup aspek penyimpanan, pengemasan, pelabelan, pengangkutan, pengolahan, dan penimbunan akhir limbah B3. Setiap tahapan memerlukan pemenuhan persyaratan teknis spesifik, seperti penyimpanan di TPS B3 yang sesuai, penggunaan kendaraan berizin untuk pengangkutan, dan metode pengolahan yang memenuhi standar.",
                "https://youtu.be/zQo5Jw-3a-0?si=gSA7QTkeAwtk1RGX",
                R.drawable.ic_launcher_foreground
        ));
        currentList.add(new RecyclingVideo(
                " Proses Pengolahan Limbah B3",
                "Proses pengolahan limbah B3 umumnya melibatkan identifikasi, pemilahan, penyimpanan sementara yang aman, dan pengangkutan menggunakan prosedur khusus. Limbah kemudian diolah menggunakan berbagai metode seperti pengolahan fisik (filtrasi), kimia (netralisasi), biologis (bioremediasi), termal (insinerasi), dan stabilisasi/solidifikasi untuk mengurangi atau menghilangkan bahayanya sebelum dibuang ke tempat pembuangan akhir yang aman. ",
                "https://youtu.be/pC2EH-1bpsM?si=TmaOKqHtAI-As2eC",
                R.drawable.ic_launcher_foreground
        ));
        currentList.add(new RecyclingVideo(
                "Cara Kelola Limbah B3 Rumah Tangga",
                "Untuk mengolah limbah B3 rumah tangga, Anda harus memilah dan menyimpannya terpisah dari sampah biasa, lalu mengumpulkan dan menyerahkannya ke fasilitas pengolahan limbah yang ditunjuk oleh pemerintah daerah. Metode pengolahan limbah B3 secara umum mencakup insinerasi, stabilisasi, dan bioremediasi, namun untuk rumah tangga, cara yang paling tepat adalah dengan penyerahan ke fasilitas khusus karena pengolahan mandiri sangat berisiko.",
                "https://youtu.be/JW_EbsnJ9Vc?si=q-NvUzw28VS7_MjB",
                R.drawable.ic_launcher_foreground
        ));

        bindCards();
    }

    private void loadCategoryElektronik() {
        currentList.clear();
        currentList.add(new RecyclingVideo(
                "Mendaur Ulang Emas Dari Memori Komputer Cpu",
                "Terdapat dua metode ekstraksi yang umum digunakan untuk pemulihan emas dari perangkat elektronik . Metode pertama menggunakan campuran asam nitrat klorida untuk melarutkan emas dan bahan kimia berbahaya lainnya untuk mengekstrak emas murni dari asam tersebut. Asap beracun dilepaskan selama proses ini.",
                "https://youtu.be/AGR_NQbaaPI?si=rbGWLYWIsz_GY9vh",
                R.drawable.ic_launcher_foreground
        ));
        currentList.add(new RecyclingVideo(
                "Mendaur Ulang Emas Dari Memori Komputer Cpu",
                "Terdapat dua metode ekstraksi yang umum digunakan untuk pemulihan emas dari perangkat elektronik . Metode pertama menggunakan campuran asam nitrat klorida untuk melarutkan emas dan bahan kimia berbahaya lainnya untuk mengekstrak emas murni dari asam tersebut. Asap beracun dilepaskan selama proses ini.",
                "https://youtu.be/AGR_NQbaaPI?si=rbGWLYWIsz_GY9vh",
                R.drawable.ic_launcher_foreground
        ));
        currentList.add(new RecyclingVideo(
                "Jangan Menimbun Sampah Elektronik di Rumah!",
                "Banyak yang tidak menyadari kalau menimbun sampah elektronik di rumah. Barang-barang elektronik yang sudah rusak atau tidak terpakai lagi seperti hp, mesin cuci, remote, kabel, dan sebagainya, kalau didiamkan akan menjadi sampah yang berbahaya. Namun, untuk membuangnya juga tidak boleh sembarangan, perlu pihak ahli yang bisa mendaur ulang. Lalu, kalau punya sampah elektronik di rumah, harus diapakan ya?",
                "https://youtu.be/0yTqG16wckE?si=dG-COMFtHOawfAcU",
                R.drawable.ic_launcher_foreground
        ));
        bindCards();
    }

    private void loadCategoryCampuran() {
        currentList.clear();
        currentList.add(new RecyclingVideo(
                "Sampah plastik jadi paving block",
                "Sampah plastik bisa diolah menjadi paving block dengan cara dilelehkan bersama pasir dan oli, kemudian dicetak. Proses ini melibatkan pemilahan dan pencucian sampah plastik, lalu memanaskannya hingga meleleh, mencampurkannya dengan pasir dan oli, dan menuangkannya ke dalam cetakan paving block. Setelah dingin, paving block siap dilepas dari cetakan.",
                "https://youtu.be/-jtywSF-rfE?si=bkPzi2Ps29Pr2EZd",
                R.drawable.ic_launcher_foreground
        ));
        currentList.add(new RecyclingVideo(
                "Cara Mengelola dan Menangani Sampah untuk Pelestarian Lingkungan",
                "Untuk melestarikan lingkungan, kelola sampah dengan cara menerapkan prinsip 3R (Reduce, Reuse, Recycle), memilah sampah di rumah menjadi organik, anorganik, dan B3, serta mengolahnya secara mandiri. Kurangi penggunaan plastik sekali pakai, gunakan kembali barang, daur ulang sampah anorganik, dan ubah sampah organik menjadi kompos atau biogas.",
                "https://youtu.be/U77req16xE4?si=xmpuFPnnfi0ovrtG",
                R.drawable.ic_launcher_foreground
        ));
        currentList.add(new RecyclingVideo(
                "Cara membuat BAHAN BAKAR sendiri dari sampah plastik",
                "Membuat bahan bakar sendiri dari sampah plastik adalah proses yang kompleks dan berpotensi berbahaya yang umumnya membutuhkan peralatan industri khusus dan keahlian teknis, terutama menggunakan metode yang disebut pirolisis.",
                "https://youtu.be/NE85Miui3bk?si=NN6M55GFW_sBVVNt",
                R.drawable.ic_launcher_foreground
        ));
        bindCards();
    }

    private void bindCards() {
        // Sembunyikan dulu semuanya
        card1.setVisibility(View.GONE);
        card2.setVisibility(View.GONE);
        card3.setVisibility(View.GONE);

        // Card 1
        if (currentList.size() > 0) {
            RecyclingVideo v1 = currentList.get(0);
            card1.setVisibility(View.VISIBLE);
            txtTitle1.setText(v1.title);
            txtDesc1.setText(v1.description);
            imgThumb1.setImageResource(v1.thumbnailRes);
            btnWatch1.setOnClickListener(view -> openYoutube(v1.url));
            card1.setOnClickListener(view -> openYoutube(v1.url));
        }

        // Card 2
        if (currentList.size() > 1) {
            RecyclingVideo v2 = currentList.get(1);
            card2.setVisibility(View.VISIBLE);
            txtTitle2.setText(v2.title);
            txtDesc2.setText(v2.description);
            imgThumb2.setImageResource(v2.thumbnailRes);
            btnWatch2.setOnClickListener(view -> openYoutube(v2.url));
            card2.setOnClickListener(view -> openYoutube(v2.url));
        }

        // Card 3
        if (currentList.size() > 2) {
            RecyclingVideo v3 = currentList.get(2);
            card3.setVisibility(View.VISIBLE);
            txtTitle3.setText(v3.title);
            txtDesc3.setText(v3.description);
            imgThumb3.setImageResource(v3.thumbnailRes);
            btnWatch3.setOnClickListener(view -> openYoutube(v3.url));
            card3.setOnClickListener(view -> openYoutube(v3.url));
        }
    }

    private void openYoutube(String url) {
        Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
        startActivity(intent);
    }
}
