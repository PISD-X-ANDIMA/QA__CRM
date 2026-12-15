PROJECT KATALON QA_CRM_A3 (web terbaru: https://andima-crm-bersatu-67.vercel.app — diperbarui 13 Des 2026)
1. Katalon Studio > File > Open Project > pilih folder QA_CRM_A3.
2. Test Cases: 10 folder UC (TC1-TC50). Script berbentuk seperti hasil Record Web, lalu ditambah variabel, verifikasi, dan screenshot.
3. Data uji ada di tab Variables tiap test case (tanpa Excel). Object dinamis di Object Repository/Page_Andima CRM (nama diawali dyn_).
4. Jalankan dengan Chrome dari Katalon Studio (tombol Run / Test Suite). Screenshot tiap TC tersimpan di folder Screenshots.
5. Semua request simpan/unggah diblokir oleh script supaya data web tidak berubah.
   Pengecualian: klaim tugas (PATCH /api/feature/A3-tasks action CLAIM) hanya diizinkan untuk jobNumber pada variabel test case.

Perubahan 13 Des 2026 (web hasil perbaikan developer):
- UC-A3-001 s.d. UC-A3-005 memakai tugas JOB-2612-0002 (per 15 Des 2026; JOB-2612-0004 dan 0003 sudah Has Issue).
  Bila tugas ini juga sudah tidak Assignment, ganti variabel jobNumber ke tugas Assignment lain di My Tasks. JOB-2612-0005 sudah Completed (12 Des 2026) sehingga tidak ada lagi di My Tasks
  -> inilah penyebab UC-A3-002/UC-A3-003 gagal di-run ("See more..." tidak ditemukan).
- "See more..." kini langsung mengklaim tugas dan membuka form; langkah "Lengkapi / Edit Laporan" diganti menunggu object span_Step 1 of 2.
- Company/Origin/Destination kini combobox: object baru button_input-customer, button_Clear_Company, dyn_field_ById, input_Search_Origin, dyn_option_Custom;
  dyn_option_Company kini //button[.//p[...]].
- Field wajib baru Commodity diisi dari variabel commodity ('Instant Noodles') sebelum Proceed.
- Kamera palsu Chrome memakai Include/files/kamera_uajy.mjpeg (logo UAJY), bukan layar hijau.
- Kamera: button_Shutter = //button[@aria-label='Take Photo']; tombol Use This Photo tidak ada lagi (langkahnya dibuat opsional).
- Pop-up validasi kini "Incomplete Form Details" dengan tombol Close (button_OK mencakup OK/Close); expectedMessage TC2, TC12, TC17, TC18, TC23 diperbarui.
- Opsi No/Yes kini div (dyn_issue_option); TC24 memeriksa opsi No tidak terpilih otomatis (div_Issue_No_Selected).
Hasil retest 13 Des 2026 (Selenium, read-only): 28 Passed, 20 Failed, 2 Skipped — lihat QA_TC_TS_UC_A3_Revisi_v1.7.docx.
