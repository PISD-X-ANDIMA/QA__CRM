# QA Squad CRM A3 — Andima CRM (Field Agent)

Repositori QA untuk modul Field Agent (UC-A3-001 s.d. UC-A3-010, TC1–TC50).

- Web yang diuji: https://andima-crm-bersatu-67.vercel.app (retest 13 Desember 2026)
- Penyusun: Ni Putu Nesa Aryani Dewi, Kadek Suwargita Gadistya Candrakasih

## Isi

| Folder | Isi |
|---|---|
| (root folder ini) | Project Katalon Studio (Test Cases, Scripts, Object Repository, Test Suites). Buka lewat *File → Open Project*. Lihat `README_CARA_PAKAI.txt`. |
| `Test Case Bug Report/` | Test Case (Dokumen QA v1.7: UC, TS, TC1–TC50 + hasil) dan Bug Report Retest 13 Des 2026, beserta PDF pratinjau. |

## Ringkasan retest 13 Desember 2026

- Test case: **28 Passed, 20 Failed, 2 Skipped** (sebelumnya 25 / 23 / 2).
- Bug: **7 Fixed** (BUG-FN-005, 006, 009, 014, 017, 019, 020), **15 masih Open**, **2 bug baru** (BUG-FN-023, BUG-FN-024).
- Penyebab UC-A3-002/003 gagal di-run di Katalon: tugas uji JOB-2612-0005 sudah Completed sehingga hilang dari My Tasks. Test case kini memakai JOB-2612-0004.

## Catatan pengujian

Semua request simpan/unggah diblokir di browser selama pengujian agar data web tidak berubah. Satu-satunya pengecualian: klaim tugas (PATCH `action: CLAIM`) untuk JOB-2612-0004, atas persetujuan tim.
