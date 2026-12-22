# ROADMAP v2.13 (bug fixes only)
Only unfinished items are listed. Delete a line when it passes its test.

4. Deleted project must not come back from the cloud. Code done. Phone test.
5. Pick contacts from phone. Code done. Phone test.
6. Restart on Google Meet / Zoom / video / audio. Links now open outside the app. Cause not proven. Phone test.
7. AI assistant. Code done. Phone test with own Gemini key.
10. Choose Google account for backup: use Share > Drive. No in-app Drive option built.
11. Build fails without keystore. Code done. Check GitHub Actions.
12. Build prints and checks the real APK SHA-1. Code done. Check GitHub Actions.
Update-over test: the release after 2.13.0 must install without uninstall. Do not build it until the user says.

## Bug fix (22 Dec)
Photo from gallery or camera did not appear (broken in 2.13.0). Code fixed and tested in browser. Phone test.

## Requested features (planned after bug fixes, not built yet)
- Staff monthly salary: data and ledger kept, with paid / unpaid / partial history.
- Labour: payment history.
- Labour "All" filter: select / unselect.
- Hold and drag to set own numbering / ranking: labour, material, suppliers, activities, site visits, contact list, deliveries, projects.
- My projects: filters for Completed, Running, Hold, Delayed etc.
- Project amount entry, and by amount which billing number is running.
- Scope of work as bullet list; per component: physical progress %, work done, work remaining, ToC status. Project progress is built from these.
- Project progress % in one ribbon, tap to switch: by work (total, completed, running, hold) or by billing / total amount.
