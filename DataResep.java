public class DataResep {
    public static MyArrayList<String> getInitialData() {
        MyArrayList<String> recipes = new MyArrayList<>(100);
        
        // --- Aneka Ayam ---
        recipes.add("Ayam Goreng Krispi");
        recipes.add("Ayam Bakar Madu");
        recipes.add("Ayam Semur Kecap");
        recipes.add("Ayam Geprek");
        recipes.add("Ayam Penyet");
        recipes.add("Ayam Rica-Rica");
        recipes.add("Ayam Betutu");
        recipes.add("Ayam Suwir Pedas");
        recipes.add("Ayam Teriyaki");
        recipes.add("Ayam Woku");
        recipes.add("Ayam Taliwang");
        recipes.add("Ayam Bumbu Rujak");
        
        // --- Aneka Daging Sapi ---
        recipes.add("Daging Rendang Padang");
        recipes.add("Daging Lada Hitam");
        recipes.add("Daging Sapi Teriyaki");
        recipes.add("Daging Sapi Balado");
        recipes.add("Daging Empal Gentong");
        recipes.add("Daging Rawon Spesial");
        recipes.add("Sapi Bistik");
        recipes.add("Sapi Gulai");
        recipes.add("Sapi Tongseng");
        recipes.add("Sapi Oseng Mercon");
        recipes.add("Bakso Sapi Kuah");
        
        // --- Aneka Kambing ---
        recipes.add("Kambing Guling");
        recipes.add("Kambing Tongseng");
        recipes.add("Kambing Gulai");
        recipes.add("Sate Kambing Bumbu Kecap");
        recipes.add("Nasi Goreng Kambing");
        
        // --- Aneka Bebek ---
        recipes.add("Bebek Goreng Madura");
        recipes.add("Bebek Bakar Bumbu Rujak");
        recipes.add("Bebek Rica-Rica");
        recipes.add("Bebek Betutu Bali");
        
        // --- Aneka Ikan ---
        recipes.add("Ikan Bakar Jimbaran");
        recipes.add("Ikan Gurame Asam Manis");
        recipes.add("Ikan Lele Goreng");
        recipes.add("Ikan Kwe Bumbu Kuning");
        recipes.add("Ikan Nila Bakar");
        recipes.add("Ikan Tongkol Balado");
        recipes.add("Ikan Bandeng Presto");
        recipes.add("Ikan Kakap Merah Kuah Asam");
        
        // --- Aneka Seafood (Cumi & Udang) ---
        recipes.add("Udang Saus Tiram");
        recipes.add("Udang Goreng Tepung");
        recipes.add("Udang Asam Manis");
        recipes.add("Udang Bakar Madu");
        recipes.add("Udang Telur Asin");
        recipes.add("Cumi Saus Padang");
        recipes.add("Cumi Asam Manis");
        recipes.add("Cumi Goreng Tepung");
        recipes.add("Cumi Hitam Bumbu Madura");
        recipes.add("Cumi Bakar Kecap");
        recipes.add("Oseng Cumi Asin Pete");
        
        // --- Aneka Nasi & Mie ---
        recipes.add("Nasi Goreng Spesial");
        recipes.add("Nasi Goreng Seafood");
        recipes.add("Nasi Goreng Kampung");
        recipes.add("Nasi Goreng Gila");
        recipes.add("Mie Goreng Jawa");
        recipes.add("Mie Kuah Pedas");
        recipes.add("Mie Ayam Pangsit");
        recipes.add("Mie Celor Palembang");
        recipes.add("Kwetiau Goreng Seafood");
        
        // --- Aneka Sayur ---
        recipes.add("Sayur Sop Bening");
        recipes.add("Sayur Lodeh");
        recipes.add("Sayur Asem Jakarta");
        recipes.add("Sayur Bayam Jagung Manis");
        recipes.add("Capcay Seafood");
        recipes.add("Tumis Kangkung Terasi");
        recipes.add("Tumis Buncis Daging Cincang");
        recipes.add("Tumis Kacang Panjang");
        recipes.add("Pecel Madiun");
        
        // --- Aneka Tahu, Tempe & Pelengkap ---
        recipes.add("Tahu Goreng Krispi");
        recipes.add("Tahu Gejrot Cirebon");
        recipes.add("Tahu Walik");
        recipes.add("Tempe Orek Manis");
        recipes.add("Tempe Mendoan");
        recipes.add("Tempe Bacem");
        recipes.add("Pepes Tahu");
        recipes.add("Perkedel Kentang");
        recipes.add("Bakwan Jagung");
        
        // --- Aneka Telur ---
        recipes.add("Telur Dadar Padang");
        recipes.add("Telur Balado Pedas");
        recipes.add("Telur Ceplok Kecap");
        recipes.add("Telur Gulung");
        recipes.add("Telur Pitan Bubur Ayam");
        recipes.add("Telur Asin Rebus");
        
        return recipes;
    }

    public static String getDetail(String menu) {
        switch (menu.toLowerCase()) {
            // ==================== ANEKA AYAM ====================
            case "ayam goreng krispi":
                return "==================================================\nRESEP: AYAM GORENG KRISPI\n==================================================\nBAHAN-BAHAN:\n- 500g Daging Ayam\n- Tepung Terigu\n- Tepung Maizena\n- 1 butir Telur Ayam\n- Bawang Putih Bubuk\n- Lada & Garam\n\nCARA MEMASAK:\nMarinasi ayam, balur tepung kering, celup telur, tepung lagi, goreng deep-fry.";
            case "ayam bakar madu":
                return "==================================================\nRESEP: AYAM BAKAR MADU\n==================================================\nBAHAN-BAHAN:\n- 1 ekor Ayam Utuh\n- 5 sdm Madu Murni\n- Kecap Manis\n- Bawang Merah & Putih\n- Ketumbar\n\nCARA MEMASAK:\nUngkep ayam dengan bumbu halus, olesi campuran madu dan mentega, bakar hingga kecokelatan.";
            case "ayam semur kecap":
                return "==================================================\nRESEP: AYAM SEMUR KECAP\n==================================================\nBAHAN-BAHAN:\n- 500g Ayam Potong\n- Kecap Manis Melimpah\n- Pala & Cengkeh\n- Bawang Merah & Putih\n- 1 buah Tomat Segar\n\nCARA MEMASAK:\nTumis bumbu, masukkan ayam dan kecap, tuang air, masak dengan api kecil hingga meresap.";
            case "ayam geprek":
                return "==================================================\nRESEP: AYAM GEPREK\n==================================================\nBAHAN-BAHAN:\n- 1 potong Ayam Krispi\n- 10 buah Cabai Rawit\n- 2 siung Bawang Putih\n- Sejumput Garam\n- Minyak Goreng Panas\n\nCARA MEMASAK:\nUlek cabai dan bawang putih, beri garam, siram minyak panas, geprek ayam krispi di atas sambal.";
            case "ayam penyet":
                return "==================================================\nRESEP: AYAM PENYET\n==================================================\nBAHAN-BAHAN:\n- 1 potong Ayam Ungkep\n- Cabai Keriting\n- Terasi Bakar\n- Tomat Merah\n- Bawang Merah\n\nCARA MEMASAK:\nGoreng ayam ungkep. Tumis bahan sambal, ulek kasar, taruh ayam di atasnya lalu tekan/penyet.";
            case "ayam rica-rica":
                return "==================================================\nRESEP: AYAM RICA-RICA\n==================================================\nBAHAN-BAHAN:\n- 500g Daging Ayam\n- Cabai Merah Keriting\n- Jahe & Serai\n- Daun Jeruk\n- Daun Kemangi Segar\n\nCARA MEMASAK:\nTumis bumbu rica kasar, masukkan ayam, beri sedikit air, masak hingga menyusut, taburi kemangi.";
            case "ayam betutu":
                return "==================================================\nRESEP: AYAM BETUTU\n==================================================\nBAHAN-BAHAN:\n- 1 ekor Ayam Utuh\n- Kunyit & Jahe\n- Kencur & Lengkuas\n- Cabai & Serai\n- Terasi Bali\n- Daun Pisang (pembungkus)\n\nCARA MEMASAK:\nLumuri ayam dengan bumbu cincang halus (base genep), bungkus daun pisang, kukus lalu panggang.";
            case "ayam suwir pedas":
                return "==================================================\nRESEP: AYAM SUWIR PEDAS\n==================================================\nBAHAN-BAHAN:\n- Dada Ayam Rebus (Suwir)\n- Cabai Merah & Rawit\n- Bawang Merah\n- Bawang Putih\n- Daun Jeruk Purut\n\nCARA MEMASAK:\nTumis bumbu halus dan daun jeruk, masukkan ayam suwir, aduk rata hingga kering meresap.";
            case "ayam teriyaki":
                return "==================================================\nRESEP: AYAM TERIYAKI\n==================================================\nBAHAN-BAHAN:\n- 300g Fillet Ayam\n- Saus Teriyaki Jepang\n- Kecap Manis\n- Bawang Bombay\n- Bawang Putih\n\nCARA MEMASAK:\nTumis bawang putih dan bombay, masukkan ayam marinasi teriyaki, masak hingga daging matang empuk.";
            case "ayam woku":
                return "==================================================\nRESEP: AYAM WOKU\n==================================================\nBAHAN-BAHAN:\n- 500g Daging Ayam\n- Daun Kunyit & Pandan\n- Daun Kemangi\n- Serai & Cabai\n- Kunyit Segar\n\nCARA MEMASAK:\nTumis bumbu halus dan dedaunan aromatik, masukkan ayam, beri air, masak sampai kuah mengental.";
            case "ayam taliwang":
                return "==================================================\nRESEP: AYAM TALIWANG\n==================================================\nBAHAN-BAHAN:\n- 1 ekor Ayam Kampung\n- Cabai Merah Kering\n- Kencur\n- Terasi Bakar\n- Bawang Merah\n\nCARA MEMASAK:\nLumuri ayam dengan bumbu halus, bakar setengah matang, lumuri lagi, bakar hingga matang sempurna.";
            case "ayam bumbu rujak":
                return "==================================================\nRESEP: AYAM BUMBU RUJAK\n==================================================\nBAHAN-BAHAN:\n- 500g Ayam Potong\n- Cabai Merah Besar\n- Kemiri Sangrai\n- Gula Jawa\n- Santan Kelapa\n- Air Asam Jawa\n\nCARA MEMASAK:\nTumis bumbu rujak, masukkan ayam dan santan, masak hingga kuah mengental dan meresap basah.";

            // ==================== ANEKA DAGING SAPI ====================
            case "daging rendang padang":
                return "==================================================\nRESEP: DAGING RENDANG PADANG\n==================================================\nBAHAN-BAHAN:\n- 500g Daging Sapi\n- 1 Liter Santan Kental\n- Daun Kunyit\n- Serai & Daun Jeruk\n- Bumbu Rendang Padang\n\nCARA MEMASAK:\nRebus santan dan bumbu halus hingga berminyak, masukkan daging, masak api kecil berjam-jam sampai hitam.";
            case "daging lada hitam":
                return "==================================================\nRESEP: DAGING LADA HITAM\n==================================================\nBAHAN-BAHAN:\n- 300g Sapi (Iris Tipis)\n- Lada Hitam Tumbuk Kasar\n- Saus Tiram\n- Kecap Manis\n- Paprika Hijau & Merah\n\nCARA MEMASAK:\nTumis bawang putih dan paprika, masukkan daging, tambahkan lada hitam dan saus, masak cepat.";
            case "daging sapi teriyaki":
                return "==================================================\nRESEP: DAGING SAPI TERIYAKI\n==================================================\nBAHAN-BAHAN:\n- 300g Sapi Slice\n- Saus Teriyaki\n- Kecap Manis\n- Bawang Bombay\n- Jahe\n\nCARA MEMASAK:\nRendam daging dengan bumbu, tumis bombay, masukkan daging marinasi, masak hingga berubah warna.";
            case "daging sapi balado":
                return "==================================================\nRESEP: DAGING SAPI BALADO\n==================================================\nBAHAN-BAHAN:\n- 400g Daging Sapi (Rebus)\n- Cabai Merah Besar\n- Bawang Merah\n- Air Asam Jawa\n\nCARA MEMASAK:\nGoreng daging sebentar. Tumis kasar cabai dan bawang merah, masukkan daging, aduk rata.";
            case "daging empal gentong":
                return "==================================================\nRESEP: DAGING EMPAL GENTONG\n==================================================\nBAHAN-BAHAN:\n- 500g Daging & Jeroan Sapi\n- Santan Kelapa\n- Daun Salam & Serai\n- Daun Kucai\n- Bubuk Cabai Kering\n\nCARA MEMASAK:\nRebus daging dengan bumbu kuning dan santan encer hingga empuk. Sajikan dengan taburan kucai.";
            case "daging rawon spesial":
                return "==================================================\nRESEP: DAGING RAWON SPESIAL\n==================================================\nBAHAN-BAHAN:\n- 500g Sapi Sandung Lamur\n- Buah Keluak Tua\n- Bawang Merah & Putih\n- Daun Jeruk\n- Tauge Pendek\n\nCARA MEMASAK:\nTumis bumbu halus keluak, masukkan ke rebusan daging, masak hingga empuk hitam. Sajikan dengan tauge.";
            case "sapi bistik":
                return "==================================================\nRESEP: SAPI BISTIK\n==================================================\nBAHAN-BAHAN:\n- 400g Daging Sapi\n- Kecap Manis\n- Saus Tomat\n- Pala Bubuk\n- Margarin\n- Kentang Goreng\n\nCARA MEMASAK:\nMasak daging dengan bumbu bistik hingga empuk kecokelatan, sajikan berdampingan dengan kentang.";
            case "sapi gulai":
                return "==================================================\nRESEP: SAPI GULAI\n==================================================\nBAHAN-BAHAN:\n- 500g Daging Sapi\n- Santan Kelapa\n- Kapulaga & Kayu Manis\n- Kunyit\n- Cabai Merah\n\nCARA MEMASAK:\nTumis bumbu gulai dan rempah kering, masukkan daging dan santan, masak hingga mengental gurih.";
            case "sapi tongseng":
                return "==================================================\nRESEP: SAPI TONGSENG\n==================================================\nBAHAN-BAHAN:\n- 300g Daging Sapi\n- Sayur Kol\n- Tomat Merah\n- Kecap Manis\n- Kuah Gulai Matang\n\nCARA MEMASAK:\nTumis bawang merah dan cabai, masukkan daging, tuang kecap dan kuah gulai, masukkan potongan kol.";
            case "sapi oseng mercon":
                return "==================================================\nRESEP: SAPI OSENG MERCON\n==================================================\nBAHAN-BAHAN:\n- 500g Tetelan & Daging Sapi\n- 100g Cabai Rawit Ulek\n- Bawang Merah\n- Batang Serai\n\nCARA MEMASAK:\nTumis bumbu mercon super pedas, masukkan tetelan empuk, aduk rata dengan sedikit kuah sisa rebusan.";
            case "bakso sapi kuah":
                return "==================================================\nRESEP: BAKSO SAPI KUAH\n==================================================\nBAHAN-BAHAN:\n- Butiran Bakso Sapi\n- Tulang Lutut Sapi (Kaldu)\n- Bawang Putih Goreng\n- Seledri & Daun Bawang\n- Lada & Garam\n\nCARA MEMASAK:\nRebus tulang sapi lama dengan bawang putih geprek, saring, masukkan bakso, beri garam dan lada.";

            // ==================== ANEKA KAMBING ====================
            case "kambing guling":
                return "==================================================\nRESEP: KAMBING GULING\n==================================================\nBAHAN-BAHAN:\n- 1 Paha Kambing Utuh\n- Ketumbar Bubuk\n- Kecap Manis\n- Bawang Putih\n- Mentega\n- Nanas Parut\n\nCARA MEMASAK:\nBalur paha kambing dengan nanas agar empuk, lumuri bumbu halus, panggang perlahan sambil dioles mentega.";
            case "kambing tongseng":
                return "==================================================\nRESEP: KAMBING TONGSENG\n==================================================\nBAHAN-BAHAN:\n- 300g Daging Kambing\n- Sayur Kol\n- Kecap Manis\n- Serai & Daun Jeruk\n- Bumbu Gulai Instan\n\nCARA MEMASAK:\nTumis bumbu, masukkan daging kambing, tambahkan kecap manis dan kuah gulai, akhiri dengan kol.";
            case "kambing gulai":
                return "==================================================\nRESEP: KAMBING GULAI\n==================================================\nBAHAN-BAHAN:\n- 500g Iga/Daging Kambing\n- Santan Encer & Kental\n- Cengkeh & Pekak\n- Bumbu Gulai Padang\n\nCARA MEMASAK:\nMasak daging kambing bersama bumbu halus rempah padang dan santan kental hingga beraroma kuat.";
            case "sate kambing bumbu kecap":
                return "==================================================\nRESEP: SATE KAMBING BUMBU KECAP\n==================================================\nBAHAN-BAHAN:\n- Daging Kambing Kotak\n- Kecap Manis\n- Cabai Rawit Iris\n- Tomat Merah\n- Bawang Merah Iris\n\nCARA MEMASAK:\nTusuk daging kambing, bakar hingga matang, sajikan dengan siraman kecap manis, irisan tomat dan cabai.";
            case "nasi goreng kambing":
                return "==================================================\nRESEP: NASI GORENG KAMBING\n==================================================\nBAHAN-BAHAN:\n- Nasi Putih Dingin\n- Daging Kambing Iris\n- Minyak Samin\n- Kecap Manis\n- Bubuk Kari Khas\n\nCARA MEMASAK:\nTumis daging kambing dengan minyak samin dan bumbu kari, masukkan nasi dan kecap, aduk merata.";

            // ==================== ANEKA BEBEK ====================
            case "bebek goreng madura":
                return "==================================================\nRESEP: BEBEK GORENG MADURA\n==================================================\nBAHAN-BAHAN:\n- 1 ekor Bebek Potong\n- Bumbu Ungkep Hitam\n- Minyak Goreng Melimpah\n\nCARA MEMASAK:\nUngkep bebek dengan bumbu pekat hingga empuk, goreng bebek dan bumbunya terpisah sampai hitam gurih.";
            case "bebek bakar bumbu rujak":
                return "==================================================\nRESEP: BEBEK BAKAR BUMBU RUJAK\n==================================================\nBAHAN-BAHAN:\n- 1 ekor Bebek\n- Cabai Merah Keriting\n- Kemiri Sangrai\n- Asam Jawa\n- Santan Cair\n\nCARA MEMASAK:\nUngkep bebek dalam bumbu rujak bersantan, angkat bebek lalu bakar sambil diolesi sisa bumbu kental.";
            case "bebek rica-rica":
                return "==================================================\nRESEP: BEBEK RICA-RICA\n==================================================\nBAHAN-BAHAN:\n- 500g Daging Bebek\n- Cabai Rawit Merah\n- Jahe Geprek\n- Daun Jeruk\n- Batang Serai\n\nCARA MEMASAK:\nTumis bumbu rica pedas, masukkan potongan bebek, masak dengan sedikit air sampai daging bebek empuk.";
            case "bebek betutu bali":
                return "==================================================\nRESEP: BEBEK BETUTU BALI\n==================================================\nBAHAN-BAHAN:\n- 1 ekor Bebek Utuh\n- Base Genep Lengkap\n- Daun Pisang Tua\n\nCARA MEMASAK:\nLumuri bebek dengan bumbu base genep minyakan, bungkus rapat dengan daun pisang, kukus matang lalu panggang.";

            // ==================== ANEKA IKAN ====================
            case "ikan bakar jimbaran":
                return "==================================================\nRESEP: IKAN BAKAR JIMBARAN\n==================================================\nBAHAN-BAHAN:\n- 1 ekor Ikan Laut Segar\n- Saus Tiram\n- Saus Tomat\n- Ketumbar Bubuk\n- Bawang Putih & Merah\n- Minyak Kelapa Asli\n\nCARA MEMASAK:\nTumis bumbu jimbaran, oleskan tebal pada ikan, bakar di atas arang hingga matang berkaramel.";
            case "ikan gurame asam manis":
                return "==================================================\nRESEP: IKAN GURAME ASAM MANIS\n==================================================\nBAHAN-BAHAN:\n- 1 ekor Gurame Fillet\n- Tepung Maizena\n- Saus Tomat Botolan\n- Nanas Potong\n- Wortel & Kacang Polong\n\nCARA MEMASAK:\nGoreng gurame tepung hingga krispi. Tumis bahan saus tomat nanas, siramkan saus di atas ikan.";
            case "ikan lele goreng":
                return "==================================================\nRESEP: IKAN LELE GORENG\n==================================================\nBAHAN-BAHAN:\n- 3 ekor Ikan Lele\n- Kunyit Segar\n- Ketumbar Bubuk\n- Bawang Putih\n- Air Jeruk Nipis\n\nCARA MEMASAK:\nBersihkan lele, marinasi dengan bumbu kuning minimal 15 menit, goreng kering garing.";
            case "ikan kwe bumbu kuning":
                return "==================================================\nRESEP: IKAN KWE BUMBU KUNING\n==================================================\nBAHAN-BAHAN:\n- 1 ekor Ikan Kwe\n- Kunyit & Jahe\n- Kemiri Sangrai\n- Serai & Daun Salam\n- Air Asam Jawa\n\nCARA MEMASAK:\nTumis bumbu halus kuning, masukkan air dan asam, masukkan ikan kwe, masak hingga kuah meresap.";
            case "ikan nila bakar":
                return "==================================================\nRESEP: IKAN NILA BAKAR\n==================================================\nBAHAN-BAHAN:\n- 2 ekor Ikan Nila\n- Kecap Manis\n- Ketumbar Bubuk\n- Bawang Putih\n- Mentega Oles\n\nCARA MEMASAK:\nLumuri ikan nila dengan bumbu halus dan kecap manis, bakar di teflon/arang hingga kecokelatan.";
            case "ikan tongkol balado":
                return "==================================================\nRESEP: IKAN TONGKOL BALADO\n==================================================\nBAHAN-BAHAN:\n- Ikan Tongkol Potong\n- Cabai Merah Keriting\n- Bawang Merah\n- Tomat Merah\n\nCARA MEMASAK:\nTumis sambal balado tumbuk kasar hingga matang harum, masukkan tongkol goreng, aduk pelan.";
            case "ikan bandeng presto":
                return "==================================================\nRESEP: IKAN BANDENG PRESTO\n==================================================\nBAHAN-BAHAN:\n- 2 ekor Ikan Bandeng\n- Kunyit & Garam\n- Bawang Putih\n- Daun Pisang (Alas)\n\nCARA MEMASAK:\nLumuri ikan dengan bumbu halus, tata di panci presto beralas daun pisang, masak 1 jam hingga duri lunak.";
            case "ikan kakap merah kuah asam":
                return "==================================================\nRESEP: IKAN KAKAP MERAH KUAH ASAM\n==================================================\nBAHAN-BAHAN:\n- Kakap Merah Potong\n- Belimbing Wuluh Iris\n- Tomat Hijau\n- Daun Kemangi Segar\n- Jahe & Kunyit\n\nCARA MEMASAK:\nRebus bumbu iris bersama air, masukkan ikan kakap dan belimbing wuluh, taburi kemangi saat matang.";

            // ==================== ANEKA SEAFOOD ====================
            case "udang saus tiram":
                return "==================================================\nRESEP: UDANG SAUS TIRAM\n==================================================\nBAHAN-BAHAN:\n- 250g Udang Segar\n- Saus Tiram Botol\n- Bawang Putih Cincang\n- Bawang Bombay Iris\n- Jahe Geprek\n\nCARA MEMASAK:\nTumis bumbu iris, masukkan udang bersih, tambahkan saus tiram dan sedikit air, masak cepat.";
            case "udang goreng tepung":
                return "==================================================\nRESEP: UDANG GORENG TEPUNG\n==================================================\nBAHAN-BAHAN:\n- 250g Udang Kupas\n- Tepung Terigu\n- Tepung Beras\n- Lada & Garam\n\nCARA MEMASAK:\nCelup udang ke adonan tepung basah, balur tepung kering, goreng terendam minyak hingga keemasan.";
            case "udang asam manis":
                return "==================================================\nRESEP: UDANG ASAM MANIS\n==================================================\nBAHAN-BAHAN:\n- 250g Udang Windu\n- Saus Tomat\n- Saus Sambal\n- Bawang Bombay\n- Jeruk Nipis\n\nCARA MEMASAK:\nTumis bombay, masukkan udang, tambahkan duo saus dan perasan jeruk nipis, aduk kental.";
            case "udang bakar madu":
                return "==================================================\nRESEP: UDANG BAKAR MADU\n==================================================\nBAHAN-BAHAN:\n- Udang Ukuran Besar\n- Madu Murni\n- Mentega Leleh\n- Bawang Putih Bubuk\n- Saus Tomat\n\nCARA MEMASAK:\nTusuk udang dengan lidi, oles bumbu madu mentega, bakar bolak-balik singkat agar tidak keras.";
            case "udang telur asin":
                return "==================================================\nRESEP: UDANG TELUR ASIN\n==================================================\nBAHAN-BAHAN:\n- Udang Goreng Tepung\n- 3 butir Kuning Telur Asin\n- Daun Kari/Salam Koja\n- Margarin Cair\n\nCARA MEMASAK:\nTumis margarin, masukkan kuning telur asin dan daun kari sampai berbusa, masukkan udang krispi.";
            case "cumi saus padang":
                return "==================================================\nRESEP: CUMI SAUS PADANG\n==================================================\nBAHAN-BAHAN:\n- 300g Cumi Segar\n- Saus Sambal Pedas\n- Saus Tiram\n- Cabai Giling Halus\n- 1 butir Telur (Kocok)\n- Daun Jeruk\n\nCARA MEMASAK:\nTumis bumbu dan saus, masukkan cumi, tuang kocokan telur untuk mengentalkan kuah merah pedas.";
            case "cumi asam manis":
                return "==================================================\nRESEP: CUMI ASAM MANIS\n==================================================\nBAHAN-BAHAN:\n- 300g Cumi-cumi\n- Saus Tomat\n- Nanas Madu\n- Bawang Bombay\n- Garam & Gula\n\nCARA MEMASAK:\nMasak cumi singkat bersama bawang bombay, masukkan saus tomat dan potongan nanas manis segar.";
            case "cumi goreng tepung":
                return "==================================================\nRESEP: CUMI GORENG TEPUNG\n==================================================\nBAHAN-BAHAN:\n- Cumi Potong Cincin\n- Tepung Maizena\n- Tepung Terigu\n- Sejumput Soda Kue\n\nCARA MEMASAK:\nBalur cumi di tepung bumbu krispi, goreng di minyak sangat panas selama 2 menit saja agar empuk.";
            case "cumi hitam bumbu madura":
                return "==================================================\nRESEP: CUMI HITAM BUMBU MADURA\n==================================================\nBAHAN-BAHAN:\n- 400g Cumi Tinta Segar\n- Bawang Merah & Putih\n- Air Asam Jawa\n- Daun Salam\n\nCARA MEMASAK:\nTumis bumbu halus, masukkan cumi beserta tintanya, masak dengan air sendiri hingga empuk hitam pekat.";
            case "cumi bakar kecap":
                return "==================================================\nRESEP: CUMI BAKAR KECAP\n==================================================\nBAHAN-BAHAN:\n- Cumi Utuh Bersih\n- Kecap Manis\n- Ketumbar Bubuk\n- Margarin\n- Bawang Putih Geprek\n\nCARA MEMASAK:\nKerat punggung cumi, rendam bumbu kecap, bakar di teflon sambil dioles margarin kecap.";
            case "oseng cumi asin pete":
                return "==================================================\nRESEP: OSENG CUMI ASIN PETE\n==================================================\nBAHAN-BAHAN:\n- Cumi Asin Rebus\n- 1 papan Pete Segar\n- Cabai Hijau Iris\n- Bawang Merah\n- Tomat Hijau\n\nCARA MEMASAK:\nTumis melimpah irisan cabai, bawang, dan pete, masukkan cumi asin, beri sedikit gula, oseng rata.";

            // ==================== ANEKA NASI & MIE ====================
            case "nasi goreng spesial":
                return "==================================================\nRESEP: NASI GORENG SPESIAL\n==================================================\nBAHAN-BAHAN:\n- Nasi Putih Dingin\n- 1 butir Telur\n- Ayam Suwir\n- Bakso Sapi Iris\n- Kecap Manis & Garam\n- Bawang Merah & Putih\n\nCARA MEMASAK:\nTumis bumbu halus dan telur orak-arik, masukkan toping, nasi, kecap, garam. Sajikan dengan telur ceplok.";
            case "nasi goreng seafood":
                return "==================================================\nRESEP: NASI GORENG SEAFOOD\n==================================================\nBAHAN-BAHAN:\n- Nasi Putih\n- Udang Kupas\n- Cumi Iris\n- Saus Tiram\n- Kecap Asin\n- Daun Bawang\n\nCARA MEMASAK:\nOseng seafood hingga matang, masukkan nasi dingin, saus tiram, dan kecap asin, aduk high-fire.";
            case "nasi goreng kampung":
                return "==================================================\nRESEP: NASI GORENG KAMPUNG\n==================================================\nBAHAN-BAHAN:\n- Nasi Dingin\n- Terasi Bakar\n- Cabai Rawit\n- Bawang Merah\n- Garam Dapur\n\nCARA MEMASAK:\nUlek bawang, cabai, terasi. Tumis harum, masukkan nasi putih, aduk rata tanpa kecap manis.";
            case "nasi goreng gila":
                return "==================================================\nRESEP: NASI GORENG GILA\n==================================================\nBAHAN-BAHAN:\n- Nasi Goreng Putih\n- Sosis Sapi Iris\n- Bakso Sapi\n- Daging Ayam Kotak\n- Sayur Kol Tumis\n- Kecap Pedas\n\nCARA MEMASAK:\nBuat nasi goreng putih. Di wajan lain tumis sosis bakso dengan saus melimpah, siram di atas nasi.";
            case "mie goreng jawa":
                return "==================================================\nRESEP: MIE GORENG JAWA\n==================================================\nBAHAN-BAHAN:\n- Mie Kuning Basah\n- Kemiri Sangrai\n- Bawang Putih\n- Kecap Manis Jawa\n- Sawi Hijau & Kol\n\nCARA MEMASAK:\nMasak mie dengan bumbu halus kemiri manis, tambahkan sayuran dan suwiran ayam kampung.";
            case "mie kuah pedas":
                return "==================================================\nRESEP: MIE KUAH PEDAS\n==================================================\nBAHAN-BAHAN:\n- Mie Telur\n- Cabai Rawit Ulek\n- 1 butir Telur Ayam\n- Sawi Hijau\n- Kaldu Bubuk\n\nCARA MEMASAK:\nREbus air bersama bumbu cabai rawit, masukkan telur langsung agar berserabut, masukkan mie dan sawi.";
            case "mie ayam pangsit":
                return "==================================================\nRESEP: MIE AYAM PANGSIT\n==================================================\nBAHAN-BAHAN:\n- Mie Basah Kenyal\n- Ayam Bumbu Kecap\n- Minyak Ayam Bawang\n- Pangsit Rebus/Goreng\n\nCARA MEMASAK:\nRacik mie di mangkuk dengan minyak ayam, beri toping ayam semur kotak dan pangsit hangat.";
            case "mie celor palembang":
                return "==================================================\nRESEP: MIE CELOR PALEMBANG\n==================================================\nBAHAN-BAHAN:\n- Mie Kuning Tebal\n- Tauge Bersih\n- Udang Galah\n- Santan Kental\n- Tepung Terigu\n- Telur Rebus Belah\n\nCARA MEMASAK:\nRebus kaldu udang dan santan kental gurih, siramkan ke atas mie dan tauge, beri irisan telur rebus.";
            case "kwetiau goreng seafood":
                return "==================================================\nRESEP: KWETIAU GORENG SEAFOOD\n==================================================\nBAHAN-BAHAN:\n- Kwetiau Basah\n- Udang & Cumi\n- Kecap Ikan\n- Kecap Manis\n- Tauge Segar\n\nCARA MEMASAK:\nTumis seafood, masukkan kwetiau, beri kecap ikan, manis, dan tauge, aduk cepat dengan api besar.";

            // ==================== ANEKA SAYUR ====================
            case "sayur sop bening":
                return "==================================================\nRESEP: SAYUR SOP BENING\n==================================================\nBAHAN-BAHAN:\n- Kentang & Wortel\n- Sayur Kubis\n- Bakso Sapi\n- Bawang Putih Goreng\n- Merica Bubuk\n\nCARA MEMASAK:\nDidihkan air, masukkan kentang wortel, beri tumisan bawang putih merica, masukkan kubis bakso.";
            case "sayur lodeh":
                return "==================================================\nRESEP: SAYUR LODEH\n==================================================\nBAHAN-BAHAN:\n- Labu Siam\n- Kacang Panjang\n- Terong Ungu\n- Santan Encer\n- Daun Salam & Lengkuas\n\nCARA MEMASAK:\nRebus bumbu iris, masukkan sayuran keras, santan encer, lalu terong kacang panjang hingga layu matang.";
            case "sayur asem jakarta":
                return "==================================================\nRESEP: SAYUR ASEM JAKARTA\n==================================================\nBAHAN-BAHAN:\n- Kacang Tanah\n- Buah Melinjo & Daunnya\n- Jagung Manis Potong\n- Labu Siam\n- Cabai & Asam Jawa\n\nCARA MEMASAK:\nDidihkan bumbu ulek kasar bersama asam jawa, masukkan jagung melinjo, menyusul daun melinjo.";
            case "sayur bayam jagung manis":
                return "==================================================\nRESEP: SAYUR BAYAM JAGUNG MANIS\n==================================================\nBAHAN-BAHAN:\n- Daun Bayam Segar\n- Jagung Manis Pipil\n- Temu Kunci Geprek\n- Bawang Merah Iris\n\nCARA MEMASAK:\nRebus air, bawang merah, dan temu kunci. Masukkan jagung dulu, terakhir masukkan bayam.";
            case "capcay seafood":
                return "==================================================\nRESEP: CAPCAY SEAFOOD\n==================================================\nBAHAN-BAHAN:\n- Wortel & Kembang Kol\n- Sawi Hijau\n- Udang Kupas\n- Bakso Ikan\n- Saus Tiram\n- Tepung Maizena\n\nCARA MEMASAK:\nTumis bawang putih dan udang, masukkan sayuran berurutan, tambahkan saus tiram, kentalkan dengan maizena.";
            case "tumis kangkung terasi":
                return "==================================================\nRESEP: TUMIS KANGKUNG TERASI\n==================================================\nBAHAN-BAHAN:\n- 2 ikat Kangkung\n- Terasi Bakar\n- Cabai Rawit Iris\n- Bawang Merah & Putih\n\nCARA MEMASAK:\nTumis bumbu ulek terasi dengan api besar, masukkan kangkung bersih, aduk cepat selama 1-2 menit saja.";
            case "tumis buncis daging cincang":
                return "==================================================\nRESEP: TUMIS BUNCIS DAGING CINCANG\n==================================================\nBAHAN-BAHAN:\n- Buncis Muda Iris\n- Daging Sapi Cincang\n- Saus Tiram\n- Bawang Putih\n\nCARA MEMASAK:\nTumis bawang putih dan daging cincang sampai matang, masukkan buncis, beri saus tiram sedikit air.";
            case "tumis kacang panjang":
                return "==================================================\nRESEP: TUMIS KACANG PANJANG\n==================================================\nBAHAN-BAHAN:\n- Kacang Panjang Iris\n- Tempe Kotak Goreng\n- Lengkuas Geprek\n- Kecap Manis\n- Cabai Merah\n\nCARA MEMASAK:\nTumis bumbu iris dan lengkuas, masukkan tempe dan kacang panjang, beri kecap manis, oseng sampai matang.";
            case "pecel madiun":
                return "==================================================\nRESEP: PECEL MADIUN\n==================================================\nBAHAN-BAHAN:\n- Tauge Rebus\n- Kangkung\n- Kacang Panjang\n- Sambal Kacang Madiun\n- Daun Jeruk Purut\n\nCARA MEMASAK:\nLarutkan bumbu pecel padat dengan air hangat, siramkan di atas tumpukan sayuran rebus segar.";

            // ==================== ANEKA TAHU & TEMPE ====================
            case "tahu goreng krispi":
                return "==================================================\nRESEP: TAHU GORENG KRISPI\n==================================================\nBAHAN-BAHAN:\n- Tahu Putih Kotak\n- Tepung Terigu\n- Baking Powder\n- Kaldu Bubuk & Air\n\nCARA MEMASAK:\nPotong tahu, celup adonan cair, goreng. Di tengah menggoreng, tuang sisa adonan encer agar krispi.";
            case "tahu gejrot cirebon":
                return "==================================================\nRESEP: TAHU GEJROT CIREBON\n==================================================\nBAHAN-BAHAN:\n- Tahu Pong Kulit\n- Gula Merah Aren\n- Asam Jawa air\n- Cabai Rawit Hijau\n- Bawang Merah Ulek\n- Garam\n\nCARA MEMASAK:\nRebus air gula asam. Ulek kasar bawang dan cabai langsung di cobek, potong tahu pong, siram kuah.";
            case "tahu walik":
                return "==================================================\nRESEP: TAHU WALIK\n==================================================\nBAHAN-BAHAN:\n- Tahu Pong Goreng\n- Adonan Bakso Ayam\n- Daging Ayam Halus\n- Tepung Tapioka\n- Bawang Putih\n\nCARA MEMASAK:\nBelah tahu tidak putus, balik bagian dalam ke luar, isi dengan adonan aci/bakso ayam, goreng garing.";
            case "tempe orek manis":
                return "==================================================\nRESEP: TEMPE OREK MANIS\n==================================================\nBAHAN-BAHAN:\n- Tempe Iris Korek Api\n- Kecap Manis Kenthal\n- Gula Merah Sisir\n- Cabai & Bawang Iris\n\nCARA MEMASAK:\nTumis bumbu iris sampai layu harum, masukkan cairan gula merah, masukkan tempe goreng, aduk cepat.";
            case "tempe mendoan":
                return "==================================================\nRESEP: TEMPE MENDOAN\n==================================================\nBAHAN-BAHAN:\n- Tempe Daun Tipis\n- Tepung Terigu\n- Daun Bawang Iris\n- Ketumbar Bubuk\n- Kunyit Halus\n\nCARA MEMASAK:\nCelup tempe ke adonan tepung kental berdaun bawang, goreng di minyak panas sebentar saja.";
            case "tempe bacem":
                return "==================================================\nRESEP: TEMPE BACEM\n==================================================\nBAHAN-BAHAN:\n- Papan Tempe Potong\n- Air Kelapa Murni\n- Gula Jawa Aren\n- Ketumbar & Lengkuas\n- Bawang Merah\n\nCARA MEMASAK:\nUngkep tempe dengan air kelapa dan bumbu hancur sampai air habis cokelat, goreng sebentar saja.";
            case "pepes tahu":
                return "==================================================\nRESEP: PEPES TAHU\n==================================================\nBAHAN-BAHAN:\n- Tahu Putih Halus\n- Daun Kemangi\n- 1 butir Telur\n- Daun Salam\n- Cabai Iris\n- Daun Pisang Pembungkus\n\nCARA MEMASAK:\nCampur tahu lumat dengan bumbu halus, kemangi, telur. Bungkus daun pisang, semat lidi, kukus lalu bakar.";
            case "perkedel kentang":
                return "==================================================\nRESEP: PERKEDEL KENTANG\n==================================================\nBAHAN-BAHAN:\n- 500g Kentang Dieng\n- Bawang Merah Goreng\n- Pala Bubuk\n- Daun Seledri Iris\n- 1 butir Telur Kocok\n\nCARA MEMASAK:\nGoreng kentang lalu haluskan. Campur bumbu dan seledri, bentuk bulat pipih, celup kocokan telur, goreng.";
            case "bakwan jagung":
                return "==================================================\nRESEP: BAKWAN JAGUNG\n==================================================\nBAHAN-BAHAN:\n- 2 buah Jagung Manis\n- Tepung Terigu\n- Tepung Beras\n- 1 butir Telur\n- Daun Bawang & Ketumbar\n\nCARA MEMASAK:\nUlek kasar sebagian jagung, campur tepung dan bumbu, sendokkan ke minyak panas, goreng krispi.";

            // ==================== ANEKA TELUR ====================
            case "telur dadar padang":
                return "==================================================\nRESEP: TELUR DADAR PADANG\n==================================================\nBAHAN-BAHAN:\n- 3 butir Telur Bebek/Ayam\n- 2 sdm Tepung Beras\n- Daun Kunyit Iris Halus\n- Daun Bawang Banyak\n- Cabai Merah Giling\n\nCARA MEMASAK:\nKocok semua bahan tebal merata, goreng di wajan datar dengan minyak agak banyak menggunakan api kecil.";
            case "telur balado pedas":
                return "==================================================\nRESEP: TELUR BALADO PEDAS\n==================================================\nBAHAN-BAHAN:\n- 5 butir Telur Rebus\n- Sambal Balado Merah\n- Cabai Merah Keriting\n- Tomat Merah\n- Minyak Goreng\n\nCARA MEMASAK:\nTumis bumbu balado hingga minyak terpisah merah cantik, masukkan telur rebus goreng, aduk rata.";
            case "telur ceplok kecap":
                return "==================================================\nRESEP: TELUR CEPLOK KECAP\n==================================================\nBAHAN-BAHAN:\n- 3 butir Telur Ceplok\n- Kecap Manis Legit\n- Bawang Putih\n- Cabai Merah Iris\n- Daun Bawang\n\nCARA MEMASAK:\nTumis bumbu iris, tuang kecap manis dan sedikit air, masukkan telur ceplok, masak hingga kuah meresap.";
            case "telur gulung":
                return "==================================================\nRESEP: TELUR GULUNG\n==================================================\nBAHAN-BAHAN:\n- 2 butir Telur Ayam\n- 5 sdm Air Matang\n- Sejumput Garam\n- Kaldu Bubuk\n- Tusuk Sate Bambu\n\nCARA MEMASAK:\nKocok telur air sampai berbusa encer. Tuang ke minyak banyak dari posisi agak tinggi, gulung cepat pakai lidi.";
            case "telur pitan bubur ayam":
                return "==================================================\nRESEP: TELUR PITAN BUBUR AYAM\n==================================================\nBAHAN-BAHAN:\n- 1 porsi Bubur Polos\n- 1 butir Telur Pitan Hitam\n- Irisan Cakwe\n- Tongcay & Seledri\n- Kecap Asin\n\nCARA MEMASAK:\nTata bubur hangat di mangkuk, letakkan potongan telur pitan hitam di atasnya beserta bahan taburan.";
            case "telur asin rebus":
                return "==================================================\nRESEP: TELUR ASIN REBUS\n==================================================\nBAHAN-BAHAN:\n- Telur Bebek Asin Mentah\n- Air Bersih\n\nCARA MEMASAK:\nCuci bersih kulit telur bebek asin dari sisa abu/tanah, rebus di air mendidih selama 30 menit hingga matang.";

            default:
                return "==================================================\nRESEP: " + menu.toUpperCase() + "\n==================================================\nBAHAN-BAHAN:\n- 1 porsi " + menu + "\n- Bumbu Rahasia\n\nCARA MEMASAK:\nSilakan hubungi admin dapur utama karena menu menggunakan resep rahasia.";
        }
    }
}