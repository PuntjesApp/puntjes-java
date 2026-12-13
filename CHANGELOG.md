# Changelog

## [1.9.0](https://github.com/PuntjesApp/puntjes-java/compare/1.8.0...1.9.0) (2026-12-13)


### Features

* regenerate from puntjes-openapi v2.9.0 ([#29](https://github.com/PuntjesApp/puntjes-java/issues/29)) ([a642fa5](https://github.com/PuntjesApp/puntjes-java/commit/a642fa53762ebeaf1cd6146d7550e1370d5e0ba6))

## [1.8.0](https://github.com/PuntjesApp/puntjes-java/compare/1.7.0...1.8.0) (2026-12-02)


### Features

* regenerate from puntjes-openapi v2.8.0 ([#27](https://github.com/PuntjesApp/puntjes-java/issues/27)) ([f8b9bc0](https://github.com/PuntjesApp/puntjes-java/commit/f8b9bc0a3252c319bca358104d3ee0ee4107a830))

## [1.7.0](https://github.com/PuntjesApp/puntjes-java/compare/1.6.0...1.7.0) (2026-11-28)


### Features

* regenerate from puntjes-openapi v2.7.0 ([#25](https://github.com/PuntjesApp/puntjes-java/issues/25)) ([e2eac0c](https://github.com/PuntjesApp/puntjes-java/commit/e2eac0c3161907f8c504110baf84b31d0e1001e4))

## [1.6.0](https://github.com/PuntjesApp/puntjes-java/compare/1.5.0...1.6.0) (2026-11-11)


### Features

* regenerate from puntjes-openapi v2.6.0 ([#23](https://github.com/PuntjesApp/puntjes-java/issues/23)) ([c5530a9](https://github.com/PuntjesApp/puntjes-java/commit/c5530a941885a9e22a160b640f83595fddde7e43))

## [1.5.0](https://github.com/PuntjesApp/puntjes-java/compare/1.4.1...1.5.0) (2026-11-06)


### Features

* regenerate from puntjes-openapi v2.5.0 ([#19](https://github.com/PuntjesApp/puntjes-java/issues/19)) ([c2598d0](https://github.com/PuntjesApp/puntjes-java/commit/c2598d0e20dcb2a5647160ad0ccf31d00288d6e5))

## [1.4.1](https://github.com/PuntjesApp/puntjes-java/compare/1.4.0...1.4.1) (2026-11-02)


### Bug Fixes

* regenerate from puntjes-openapi v2.4.1 ([#16](https://github.com/PuntjesApp/puntjes-java/issues/16)) ([e3ad18c](https://github.com/PuntjesApp/puntjes-java/commit/e3ad18c9eb0d1cd4b8f611560ab5df9285f121d4))

## [1.4.0](https://github.com/PuntjesApp/puntjes-java/compare/1.3.0...1.4.0) (2026-10-30)


### Features

* regenerate from puntjes-openapi v2.4.0 ([#14](https://github.com/PuntjesApp/puntjes-java/issues/14)) ([ec5138a](https://github.com/PuntjesApp/puntjes-java/commit/ec5138ac28cac30560b46f2f4310c1308e41a154))

## [1.3.0](https://github.com/PuntjesApp/puntjes-java/compare/1.2.1...1.3.0) (2026-10-26)


### Features

* regenerate from puntjes-openapi v2.3.0 ([#10](https://github.com/PuntjesApp/puntjes-java/issues/10)) ([e3de300](https://github.com/PuntjesApp/puntjes-java/commit/e3de300d6346895917c7bb104eb3a3dec3d018cb))

## [1.2.1](https://github.com/PuntjesApp/puntjes-java/compare/1.2.0...1.2.1) (2026-10-18)


### Bug Fixes

* make an optional request body optional again ([#8](https://github.com/PuntjesApp/puntjes-java/issues/8)) ([f1c502e](https://github.com/PuntjesApp/puntjes-java/commit/f1c502e4e7519d430274c13aff1318764afabd41))

## [1.2.0](https://github.com/PuntjesApp/puntjes-java/compare/1.1.0...1.2.0) (2026-10-18)


### ⚠ BREAKING CHANGES

* redemptions verify now takes a body. The spec made the body optional, but the generator makes it a required argument.
  The four methods of `VerifyRequestBuilder` (`post`, `toPostRequestInformation`, and their overloads with a configuration) take a `VerifyRedemptionData` as first argument.
  * before: `.verify().post()`
  * after: `.verify().post(new VerifyRedemptionData())`
  * 1.2.1 makes the body optional again, so both calls work.


### Features

* regenerate from puntjes-openapi v2.2.0 ([#5](https://github.com/PuntjesApp/puntjes-java/issues/5)) ([b30e38d](https://github.com/PuntjesApp/puntjes-java/commit/b30e38dc6b0c907c81921c23542ca375a02fabb0))

## [1.1.0](https://github.com/PuntjesApp/puntjes-java/compare/1.0.0...1.1.0) (2026-10-15)


### Features

* regenerate from puntjes-openapi v2.1.0 ([#3](https://github.com/PuntjesApp/puntjes-java/issues/3)) ([501b2f3](https://github.com/PuntjesApp/puntjes-java/commit/501b2f3528d865d2f65ea0c9b81303a4d158b56e))

## 1.0.0 (2026-10-12)


### Features

* the Java SDK, generated from api.json and released on JitPack ([#1](https://github.com/PuntjesApp/puntjes-java/issues/1)) ([a5a4af5](https://github.com/PuntjesApp/puntjes-java/commit/a5a4af584e403d318c3ecd08b86d8c6520ef5932))
