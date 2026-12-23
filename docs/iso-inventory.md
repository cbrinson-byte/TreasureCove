# Treasure Cove ISO inventory — Luna, Dec 23 2026
TREASURE_CO.iso 159 MB, ISO9660 label TREASURE_CO.
Game data in TCVWINCD/: TCVWIN.EXE/TCVWIN32.EXE,
TCV.DLL, TCV16.DLL (6.6 MB), TCV256.DLL (5.4 MB) art/data,
sound DLLs TC2-TC6 + TCVSOUND (about 62 MB total),
SOUNDS/ 26 MIDI tracks: cave, chariot, circus, closing,
finale, intro, mouth, play areas 1-3, shark park, spooky,
B and E variants each.
Installer/registration folders INST_16, INST_32, EREG —
not game content. Next: extract art/sound resources from
DLLs, map scenes, first playable shore.

Extracted Dec 23: 68 files, 83 MB in workspace
iso-extract/. TCV.DLL holds readable clue/question text
(shark/cave/circus reading passages) — data readable,
same road as Mountain. Next: resource extraction from
TCV256.DLL art, scene map, first playable shore.
Art: TCV256.DLL "256 Color PMAPs", Borland C++ 1993,
custom PMAP format, no BMP/PNG inside. Decoding PMAP
is its own slice; fallback redraw original-style art.
PMAP decoding progress: NE resource table parsed —
1,513 PMAP resources, 5.34 MB total. Headers start
width/height words then "RUND" marker, RLE-style data.
Stopping point Dec 23; next decode RUND runs to pixels.
