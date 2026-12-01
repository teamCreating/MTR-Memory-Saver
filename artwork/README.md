# Pack icon source

`pack-icon-source.png` is the user-supplied MTR RAM + CM pixel emblem icon,
stored as a lossless 512 × 512 RGB PNG.

Source SHA-256: `27c78cb6b5f13c0f996712bfbedeba87360906856edb2c9173093497c1c378e7`.

Run `tools/render_pack_icon.py` with the optional Pillow artwork dependency to
generate `src/main/resources/pack.png` (RGBA PNG SHA-256: `bff0021a4d8982abd4a98cf952edfba4670fd8f30ceea43f90f5754b8a9597a8`). The default conversion preserves the full
square composition, converts to RGBA and resizes to 512 × 512 with Lanczos sampling.
`--source`, `--size` and `--output` can select alternate inputs and preview outputs.
