## 6.6.0

### Upgrading

* Requires Java 11 or newer. The Kotlin DSL and its public JVM signatures are unchanged.
* Upgrade dotenv-java from 3.2.0 to [3.3.0](https://github.com/cdimascio/dotenv-java/releases/tag/v3.3.0). Double-quoted values with missing closing quotes or invalid trailing text now raise a `DotenvException` in strict mode. Malformed entry errors report a line number without echoing secrets.

### Changes

* Preserve apostrophes, embedded hashes and multiline values through the Kotlin DSL. Add regression tests for strict and lenient parsing.
* Document file-only iteration with `Dotenv.Filter.DECLARED_IN_ENV_FILE` ([#68](https://github.com/cdimascio/dotenv-kotlin/issues/68)).
* Build with Kotlin 2.3.21 and Kotlin 2.0 language metadata. Upgrade the standard library to 2.0.21 and test Kotlin 1.9.22 and 2.5.0 consumers.
* Update Maven plugins, Dokka, JUnit Jupiter and JaCoCo. Test on JDKs 11, 17, 21, 25 and 27.
* Build signed releases on JDK 25. Replace OSSRH staging with manual Central Portal publishing and disable uploads by default.

##  (2025-02-22)

* v6.5.0 ([e8008bd](https://github.com/cdimascio/dotenv-kotlin/commit/e8008bd))
* v6.5.1 ([66d9aa4](https://github.com/cdimascio/dotenv-kotlin/commit/66d9aa4))



##  (2025-02-22)

* v6.5.0 ([e8008bd](https://github.com/cdimascio/dotenv-kotlin/commit/e8008bd))



##  (2024-12-16)

* v6.5.0 ([e5481ad](https://github.com/cdimascio/dotenv-kotlin/commit/e5481ad))



##  (2024-09-02)

* Upgrade to dotenv-java v3.0.0 (#69) ([bd94e57](https://github.com/cdimascio/dotenv-kotlin/commit/bd94e57)), closes [#69](https://github.com/cdimascio/dotenv-kotlin/issues/69)
* v6.4.2 ([68c5514](https://github.com/cdimascio/dotenv-kotlin/commit/68c5514))
* v6.4.2 - upgrades to latest dotenv-java core ([4a9cc06](https://github.com/cdimascio/dotenv-kotlin/commit/4a9cc06))



##  (2023-01-16)

* Add documentation for flutter usage (#67) ([38824db](https://github.com/cdimascio/dotenv-kotlin/commit/38824db)), closes [#67](https://github.com/cdimascio/dotenv-kotlin/issues/67)
* change history ([9d6c11c](https://github.com/cdimascio/dotenv-kotlin/commit/9d6c11c))
* update example deps ([07be1aa](https://github.com/cdimascio/dotenv-kotlin/commit/07be1aa))
* Update README.md ([ab7a48a](https://github.com/cdimascio/dotenv-kotlin/commit/ab7a48a))
* Update README.md ([41abbe8](https://github.com/cdimascio/dotenv-kotlin/commit/41abbe8))
* v6.4.0 ([20917de](https://github.com/cdimascio/dotenv-kotlin/commit/20917de))
* v6.4.0 ([d6be091](https://github.com/cdimascio/dotenv-kotlin/commit/d6be091))
* v6.4.1 ([3b75b33](https://github.com/cdimascio/dotenv-kotlin/commit/3b75b33))



## <small>6.3.1 (2022-05-29)</small>

* 6.3.0 upgrade dotenv-java and kotlin ([2dcd5e1](https://github.com/cdimascio/dotenv-kotlin/commit/2dcd5e1))
* Add Kotlin DSL to readme (#58) ([602a08a](https://github.com/cdimascio/dotenv-kotlin/commit/602a08a)), closes [#58](https://github.com/cdimascio/dotenv-kotlin/issues/58)
* Bump junit from 4.12 to 4.13.1 (#53) ([935f187](https://github.com/cdimascio/dotenv-kotlin/commit/935f187)), closes [#53](https://github.com/cdimascio/dotenv-kotlin/issues/53)
* change history ([90c5b7f](https://github.com/cdimascio/dotenv-kotlin/commit/90c5b7f))
* Create dependabot.yml ([357a48a](https://github.com/cdimascio/dotenv-kotlin/commit/357a48a))
* Create java-dotenv.pom ([b4a73e7](https://github.com/cdimascio/dotenv-kotlin/commit/b4a73e7))
* increment minor version + dotenv-java upgrade ([d676144](https://github.com/cdimascio/dotenv-kotlin/commit/d676144))
* Link Maven Central badge to the artifact page (#54) ([98820ee](https://github.com/cdimascio/dotenv-kotlin/commit/98820ee)), closes [#54](https://github.com/cdimascio/dotenv-kotlin/issues/54)
* specify kotlin jvm target ([a3c8abf](https://github.com/cdimascio/dotenv-kotlin/commit/a3c8abf))
* Sync README.md with current version (#56) ([f7f6685](https://github.com/cdimascio/dotenv-kotlin/commit/f7f6685)), closes [#56](https://github.com/cdimascio/dotenv-kotlin/issues/56)
* update contributing ([9ec2fd8](https://github.com/cdimascio/dotenv-kotlin/commit/9ec2fd8))
* Update Dsl.kt ([966a915](https://github.com/cdimascio/dotenv-kotlin/commit/966a915))
* Update README.md ([671c2e5](https://github.com/cdimascio/dotenv-kotlin/commit/671c2e5))
* Update README.md ([ee13d83](https://github.com/cdimascio/dotenv-kotlin/commit/ee13d83))
* v6.3.0 ([39f26ce](https://github.com/cdimascio/dotenv-kotlin/commit/39f26ce))
* v6.3.0 ([535786a](https://github.com/cdimascio/dotenv-kotlin/commit/535786a))
* v6.3.1 - fix asset paths via update to dotenv-java ([4907acc](https://github.com/cdimascio/dotenv-kotlin/commit/4907acc))
* docs: add HarryHenryGebel as a contributor (#57) ([5a284f1](https://github.com/cdimascio/dotenv-kotlin/commit/5a284f1)), closes [#57](https://github.com/cdimascio/dotenv-kotlin/issues/57)
* docs: add NyCodeGHG as a contributor (#59) ([2a3c26a](https://github.com/cdimascio/dotenv-kotlin/commit/2a3c26a)), closes [#59](https://github.com/cdimascio/dotenv-kotlin/issues/59)



## <small>6.2.1 (2020-10-02)</small>

* update to latest dotenv-java dep (#51) ([c8cfa27](https://github.com/cdimascio/dotenv-kotlin/commit/c8cfa27)), closes [#51](https://github.com/cdimascio/dotenv-kotlin/issues/51)
* upgrade dotenv-java ([53ffe12](https://github.com/cdimascio/dotenv-kotlin/commit/53ffe12))
* v6.2.1 ([f3f42e6](https://github.com/cdimascio/dotenv-kotlin/commit/f3f42e6))



## <small>6.1.1 (2020-09-25)</small>

* cleanup pom ([f067bba](https://github.com/cdimascio/dotenv-kotlin/commit/f067bba))
* enhance ci ([2915dd0](https://github.com/cdimascio/dotenv-kotlin/commit/2915dd0))
* extract pure java dotenv into dep ([a3094dd](https://github.com/cdimascio/dotenv-kotlin/commit/a3094dd))
* fix coverage report ([8c0012b](https://github.com/cdimascio/dotenv-kotlin/commit/8c0012b))
* logo ([ccf2b83](https://github.com/cdimascio/dotenv-kotlin/commit/ccf2b83))
* rebranding ([d1c6f50](https://github.com/cdimascio/dotenv-kotlin/commit/d1c6f50))
* Update BasicTests.kt ([6f65c50](https://github.com/cdimascio/dotenv-kotlin/commit/6f65c50))
* update README ([982729c](https://github.com/cdimascio/dotenv-kotlin/commit/982729c))
* update README ([3bd2170](https://github.com/cdimascio/dotenv-kotlin/commit/3bd2170))
* Update README.md ([c06725f](https://github.com/cdimascio/dotenv-kotlin/commit/c06725f))
* Update README.md ([75cc744](https://github.com/cdimascio/dotenv-kotlin/commit/75cc744))
* Update README.md ([d01d17a](https://github.com/cdimascio/dotenv-kotlin/commit/d01d17a))
* Update README.md ([cfabda8](https://github.com/cdimascio/dotenv-kotlin/commit/cfabda8))
* Update README.md ([f7bdaee](https://github.com/cdimascio/dotenv-kotlin/commit/f7bdaee))
* Update README.md ([77366df](https://github.com/cdimascio/dotenv-kotlin/commit/77366df))
* Update README.md ([2fc8d44](https://github.com/cdimascio/dotenv-kotlin/commit/2fc8d44))
* Update README.md ([930f1fb](https://github.com/cdimascio/dotenv-kotlin/commit/930f1fb))
* Update README.md ([de05e50](https://github.com/cdimascio/dotenv-kotlin/commit/de05e50))
* Update README.md ([bc6ccb5](https://github.com/cdimascio/dotenv-kotlin/commit/bc6ccb5))
* Update README.md ([16d91ae](https://github.com/cdimascio/dotenv-kotlin/commit/16d91ae))
* Update README.md ([163c6b6](https://github.com/cdimascio/dotenv-kotlin/commit/163c6b6))
* upgrade deps ([fe3b26d](https://github.com/cdimascio/dotenv-kotlin/commit/fe3b26d))
* Use "apply" block function for Builder ([ff9b171](https://github.com/cdimascio/dotenv-kotlin/commit/ff9b171))
* V6 (#49) ([4bcea9d](https://github.com/cdimascio/dotenv-kotlin/commit/4bcea9d)), closes [#49](https://github.com/cdimascio/dotenv-kotlin/issues/49)
* V6 (#50) ([201010c](https://github.com/cdimascio/dotenv-kotlin/commit/201010c)), closes [#50](https://github.com/cdimascio/dotenv-kotlin/issues/50)
* docs: update .all-contributorsrc [skip ci] ([9dd08f2](https://github.com/cdimascio/dotenv-kotlin/commit/9dd08f2))
* docs: update README.md [skip ci] ([50d532e](https://github.com/cdimascio/dotenv-kotlin/commit/50d532e))



## <small>5.2.1 (2020-07-19)</small>

* (fix) #38 classpath .env resource ([72a045c](https://github.com/cdimascio/dotenv-kotlin/commit/72a045c)), closes [#38](https://github.com/cdimascio/dotenv-kotlin/issues/38)
* add sav entry ([076386b](https://github.com/cdimascio/dotenv-kotlin/commit/076386b))
* Create FUNDING.yml ([c42eac6](https://github.com/cdimascio/dotenv-kotlin/commit/c42eac6))
* increment version and update deps ([82d8b43](https://github.com/cdimascio/dotenv-kotlin/commit/82d8b43))
* logo ([2a7f6d3](https://github.com/cdimascio/dotenv-kotlin/commit/2a7f6d3))
* logo refresh ([64e7f19](https://github.com/cdimascio/dotenv-kotlin/commit/64e7f19))
* Make dotenv env variables available in System.getProperty() too #40 ([8f45194](https://github.com/cdimascio/dotenv-kotlin/commit/8f45194)), closes [#40](https://github.com/cdimascio/dotenv-kotlin/issues/40)
* Make dotenv env variables available in System.getProperty() too #40 ([bb88469](https://github.com/cdimascio/dotenv-kotlin/commit/bb88469)), closes [#40](https://github.com/cdimascio/dotenv-kotlin/issues/40)
* minor cleanup ([d9db772](https://github.com/cdimascio/dotenv-kotlin/commit/d9db772))
* specify jdk ([72bb66f](https://github.com/cdimascio/dotenv-kotlin/commit/72bb66f))
* update banner ([5d64fcc](https://github.com/cdimascio/dotenv-kotlin/commit/5d64fcc))
* update banner ([148226f](https://github.com/cdimascio/dotenv-kotlin/commit/148226f))
* update contributing ([5275ed7](https://github.com/cdimascio/dotenv-kotlin/commit/5275ed7))
* Update CONTRIBUTING.md ([6191b21](https://github.com/cdimascio/dotenv-kotlin/commit/6191b21))
* Update CONTRIBUTING.md ([ec56077](https://github.com/cdimascio/dotenv-kotlin/commit/ec56077))
* Update CONTRIBUTING.md ([6cecc7b](https://github.com/cdimascio/dotenv-kotlin/commit/6cecc7b))
* Update Dotenv.kt ([3b991d3](https://github.com/cdimascio/dotenv-kotlin/commit/3b991d3))
* Update JavaTests.java ([f0dc3dd](https://github.com/cdimascio/dotenv-kotlin/commit/f0dc3dd))
* update README ([67dadf3](https://github.com/cdimascio/dotenv-kotlin/commit/67dadf3))
* update README ([ec2e454](https://github.com/cdimascio/dotenv-kotlin/commit/ec2e454))
* Update README.md ([e30a57b](https://github.com/cdimascio/dotenv-kotlin/commit/e30a57b))
* Update README.md ([d134a86](https://github.com/cdimascio/dotenv-kotlin/commit/d134a86))
* Update README.md ([686d1e9](https://github.com/cdimascio/dotenv-kotlin/commit/686d1e9))
* Update README.md ([91d647c](https://github.com/cdimascio/dotenv-kotlin/commit/91d647c))
* Update README.md ([1121760](https://github.com/cdimascio/dotenv-kotlin/commit/1121760))
* Update README.md ([e60b37a](https://github.com/cdimascio/dotenv-kotlin/commit/e60b37a))
* Update README.md ([b7e124c](https://github.com/cdimascio/dotenv-kotlin/commit/b7e124c))
* Update README.md ([b2c0125](https://github.com/cdimascio/dotenv-kotlin/commit/b2c0125))
* Update README.md ([3e0d95d](https://github.com/cdimascio/dotenv-kotlin/commit/3e0d95d))
* Update README.md ([34a353a](https://github.com/cdimascio/dotenv-kotlin/commit/34a353a))
* upgrade kotlin ([f496d19](https://github.com/cdimascio/dotenv-kotlin/commit/f496d19))
* upgrade kt ([8b48b60](https://github.com/cdimascio/dotenv-kotlin/commit/8b48b60))
* v5.1.1 ([8d12432](https://github.com/cdimascio/dotenv-kotlin/commit/8d12432))



## <small>5.1.1 (2019-07-18)</small>

* add multi-line test ([9d07969](https://github.com/cdimascio/dotenv-kotlin/commit/9d07969))
* Update banner ([e4df7f8](https://github.com/cdimascio/dotenv-kotlin/commit/e4df7f8))
* Update CONTRIBUTING.md ([ae04754](https://github.com/cdimascio/dotenv-kotlin/commit/ae04754))
* Update CONTRIBUTING.md ([3fc399b](https://github.com/cdimascio/dotenv-kotlin/commit/3fc399b))
* Update README.md ([3b6a032](https://github.com/cdimascio/dotenv-kotlin/commit/3b6a032))
* Update README.md ([9460e37](https://github.com/cdimascio/dotenv-kotlin/commit/9460e37))
* Update README.md ([5f6d658](https://github.com/cdimascio/dotenv-kotlin/commit/5f6d658))
* Update README.md ([12e6d38](https://github.com/cdimascio/dotenv-kotlin/commit/12e6d38))
* Update README.md ([e8f5d9e](https://github.com/cdimascio/dotenv-kotlin/commit/e8f5d9e))
* docs: create .all-contributorsrc ([5c24f97](https://github.com/cdimascio/dotenv-kotlin/commit/5c24f97))
* docs: update .all-contributorsrc ([8cbffa1](https://github.com/cdimascio/dotenv-kotlin/commit/8cbffa1))
* docs: update .all-contributorsrc ([422748b](https://github.com/cdimascio/dotenv-kotlin/commit/422748b))
* docs: update .all-contributorsrc ([da10b58](https://github.com/cdimascio/dotenv-kotlin/commit/da10b58))
* docs: update README.md ([52cc312](https://github.com/cdimascio/dotenv-kotlin/commit/52cc312))
* docs: update README.md ([d78e3b0](https://github.com/cdimascio/dotenv-kotlin/commit/d78e3b0))
* docs: update README.md ([0bd6289](https://github.com/cdimascio/dotenv-kotlin/commit/0bd6289))
* docs: update README.md ([5ccab50](https://github.com/cdimascio/dotenv-kotlin/commit/5ccab50))



## 5.1.0 (2019-04-30)

* (fix) #25 Dotenv entries() result is not overridden by environment variables ([54f38c0](https://github.com/cdimascio/dotenv-kotlin/commit/54f38c0)), closes [#25](https://github.com/cdimascio/dotenv-kotlin/issues/25)
* add new pom ([32e9095](https://github.com/cdimascio/dotenv-kotlin/commit/32e9095))
* cleanup tests ([c12e00c](https://github.com/cdimascio/dotenv-kotlin/commit/c12e00c))
* Option to only load .env file env vars ([6753e7c](https://github.com/cdimascio/dotenv-kotlin/commit/6753e7c))
* update pom ([434e20b](https://github.com/cdimascio/dotenv-kotlin/commit/434e20b))
* update poms ([a0c8345](https://github.com/cdimascio/dotenv-kotlin/commit/a0c8345))
* update readme ([f7d6030](https://github.com/cdimascio/dotenv-kotlin/commit/f7d6030))
* Update README.md ([53d4bc4](https://github.com/cdimascio/dotenv-kotlin/commit/53d4bc4))
* Update README.md ([9d9ae0c](https://github.com/cdimascio/dotenv-kotlin/commit/9d9ae0c))
* Update README.md ([7e316c8](https://github.com/cdimascio/dotenv-kotlin/commit/7e316c8))



## 4.1.0 (2019-03-02)

* add api to iterator over env entries ([f6439c9](https://github.com/cdimascio/dotenv-kotlin/commit/f6439c9))
* add pom ([9f94498](https://github.com/cdimascio/dotenv-kotlin/commit/9f94498))
* Add test/java for testing ([b06e85e](https://github.com/cdimascio/dotenv-kotlin/commit/b06e85e))
* Fix JavaTests ([c8f6980](https://github.com/cdimascio/dotenv-kotlin/commit/c8f6980))
* provide ability to iterate over environment vars ([efab707](https://github.com/cdimascio/dotenv-kotlin/commit/efab707))
* revert iterator ([e88d2b2](https://github.com/cdimascio/dotenv-kotlin/commit/e88d2b2))
* update pom ([421a306](https://github.com/cdimascio/dotenv-kotlin/commit/421a306))
* update pom ([6ed924c](https://github.com/cdimascio/dotenv-kotlin/commit/6ed924c))
* update pom ([6e2e4b1](https://github.com/cdimascio/dotenv-kotlin/commit/6e2e4b1))
* update readme ([2a552fd](https://github.com/cdimascio/dotenv-kotlin/commit/2a552fd))
* update readme ([fad0c61](https://github.com/cdimascio/dotenv-kotlin/commit/fad0c61))
* update readme ([a440cce](https://github.com/cdimascio/dotenv-kotlin/commit/a440cce))
* update readme ([378f5ff](https://github.com/cdimascio/dotenv-kotlin/commit/378f5ff))
* update readme ([40b7c1c](https://github.com/cdimascio/dotenv-kotlin/commit/40b7c1c))
* update readme ([babc52c](https://github.com/cdimascio/dotenv-kotlin/commit/babc52c))
* update readme ([dc34f4b](https://github.com/cdimascio/dotenv-kotlin/commit/dc34f4b))
* update readme ([c965ee4](https://github.com/cdimascio/dotenv-kotlin/commit/c965ee4))
* Update README.md ([4ee09d0](https://github.com/cdimascio/dotenv-kotlin/commit/4ee09d0))
* Update README.md ([9463cb6](https://github.com/cdimascio/dotenv-kotlin/commit/9463cb6))
* fix: Quoted variable #18 ([2d44b08](https://github.com/cdimascio/dotenv-kotlin/commit/2d44b08)), closes [#18](https://github.com/cdimascio/dotenv-kotlin/issues/18)
* feat: provide ability to iterate over the environment ([21fb025](https://github.com/cdimascio/dotenv-kotlin/commit/21fb025))



## <small>3.3.1 (2019-02-24)</small>

* Add `get(env, def)`. As Java has no Elvis operator, `get(env, def)` is much handy. ([4ba7182](https://github.com/cdimascio/dotenv-kotlin/commit/4ba7182))
* Add more tests ([2bda8c2](https://github.com/cdimascio/dotenv-kotlin/commit/2bda8c2))
* Delete settings.xml ([d9aedb3](https://github.com/cdimascio/dotenv-kotlin/commit/d9aedb3))
* Ignore *.iml file ([042ba66](https://github.com/cdimascio/dotenv-kotlin/commit/042ba66))
* increment version and update kotlin ([3b58d7e](https://github.com/cdimascio/dotenv-kotlin/commit/3b58d7e))
* No need packing kotlin-stdlib ([7cb0179](https://github.com/cdimascio/dotenv-kotlin/commit/7cb0179))
* Update .editorconfig ([fb5c4bd](https://github.com/cdimascio/dotenv-kotlin/commit/fb5c4bd))
* Update compositor.json via compositor.io ([ed4dd7f](https://github.com/cdimascio/dotenv-kotlin/commit/ed4dd7f))
* Update compositor.json via compositor.io ([fcd2dca](https://github.com/cdimascio/dotenv-kotlin/commit/fcd2dca))
* Update compositor.json via compositor.io ([75a4e8b](https://github.com/cdimascio/dotenv-kotlin/commit/75a4e8b))
* Update compositor.json via compositor.io ([da7c77f](https://github.com/cdimascio/dotenv-kotlin/commit/da7c77f))
* Update compositor.json via compositor.io ([dd577fa](https://github.com/cdimascio/dotenv-kotlin/commit/dd577fa))
* Update CONTRIBUTING.md ([c4d2c22](https://github.com/cdimascio/dotenv-kotlin/commit/c4d2c22))
* Update CONTRIBUTING.md ([e4dfb7c](https://github.com/cdimascio/dotenv-kotlin/commit/e4dfb7c))
* Update LICENSE ([babea77](https://github.com/cdimascio/dotenv-kotlin/commit/babea77))
* update readme ([8ce2b13](https://github.com/cdimascio/dotenv-kotlin/commit/8ce2b13))
* Update README.md ([e4ed5d6](https://github.com/cdimascio/dotenv-kotlin/commit/e4ed5d6))
* Update README.md ([d69d250](https://github.com/cdimascio/dotenv-kotlin/commit/d69d250))
* Update README.md ([05eabf6](https://github.com/cdimascio/dotenv-kotlin/commit/05eabf6))
* Update README.md ([9f567b8](https://github.com/cdimascio/dotenv-kotlin/commit/9f567b8))
* Update README.md ([43affa1](https://github.com/cdimascio/dotenv-kotlin/commit/43affa1))



## <small>3.1.7 (2018-11-14)</small>

* javadoc updates ([9832444](https://github.com/cdimascio/dotenv-kotlin/commit/9832444))
* remove dead code ([73eb09c](https://github.com/cdimascio/dotenv-kotlin/commit/73eb09c))
* reverse dir repair logic ([a2ca9fa](https://github.com/cdimascio/dotenv-kotlin/commit/a2ca9fa))
* test updates for windows ([835b130](https://github.com/cdimascio/dotenv-kotlin/commit/835b130))
* Update compositor.json via compositor.io ([42a6df5](https://github.com/cdimascio/dotenv-kotlin/commit/42a6df5))
* Update compositor.json via compositor.io ([d1c7acb](https://github.com/cdimascio/dotenv-kotlin/commit/d1c7acb))
* Update compositor.json via compositor.io ([ae81c48](https://github.com/cdimascio/dotenv-kotlin/commit/ae81c48))
* Update compositor.json via compositor.io ([010724b](https://github.com/cdimascio/dotenv-kotlin/commit/010724b))
* update readme ([639f648](https://github.com/cdimascio/dotenv-kotlin/commit/639f648))
* update readme ([919005d](https://github.com/cdimascio/dotenv-kotlin/commit/919005d))
* update readme ([37740fb](https://github.com/cdimascio/dotenv-kotlin/commit/37740fb))
* Update README.md ([021765e](https://github.com/cdimascio/dotenv-kotlin/commit/021765e))
* update version ([5b120a9](https://github.com/cdimascio/dotenv-kotlin/commit/5b120a9))
* update version ([22d4474](https://github.com/cdimascio/dotenv-kotlin/commit/22d4474))
* update version ([4ca6e45](https://github.com/cdimascio/dotenv-kotlin/commit/4ca6e45))
* update version ([a718da1](https://github.com/cdimascio/dotenv-kotlin/commit/a718da1))
* Use removeSuffix instead of substring ([bba8760](https://github.com/cdimascio/dotenv-kotlin/commit/bba8760))
* v.3.1.7 mods ([82f1620](https://github.com/cdimascio/dotenv-kotlin/commit/82f1620))
* windows fix: update default search path ([ebe5bdc](https://github.com/cdimascio/dotenv-kotlin/commit/ebe5bdc))



## <small>3.1.4 (2018-11-12)</small>

* Add Codacy badge ([76797bf](https://github.com/cdimascio/dotenv-kotlin/commit/76797bf))
* add javadoc ([cc9c03a](https://github.com/cdimascio/dotenv-kotlin/commit/cc9c03a))
* fix lint issues ([e2da613](https://github.com/cdimascio/dotenv-kotlin/commit/e2da613))
* incr ver ([5a2d9fc](https://github.com/cdimascio/dotenv-kotlin/commit/5a2d9fc))
* Update compositor.json via compositor.io ([653059f](https://github.com/cdimascio/dotenv-kotlin/commit/653059f))
* Update compositor.json via compositor.io ([981f561](https://github.com/cdimascio/dotenv-kotlin/commit/981f561))
* Update compositor.json via compositor.io ([5fa9818](https://github.com/cdimascio/dotenv-kotlin/commit/5fa9818))
* Update compositor.json via compositor.io ([f0cfe33](https://github.com/cdimascio/dotenv-kotlin/commit/f0cfe33))
* Update README.md ([1846f4e](https://github.com/cdimascio/dotenv-kotlin/commit/1846f4e))
* Update README.md ([f536c13](https://github.com/cdimascio/dotenv-kotlin/commit/f536c13))
* Update README.md ([4e7d205](https://github.com/cdimascio/dotenv-kotlin/commit/4e7d205))



## <small>3.1.3 (2018-11-09)</small>

* Create CODE_OF_CONDUCT.md ([b24d58b](https://github.com/cdimascio/dotenv-kotlin/commit/b24d58b))
* improvements for vv3.1.3 ([ad0560d](https://github.com/cdimascio/dotenv-kotlin/commit/ad0560d))
* Update compositor.json via compositor.io ([1a130cb](https://github.com/cdimascio/dotenv-kotlin/commit/1a130cb))
* Update compositor.json via compositor.io ([fc043bf](https://github.com/cdimascio/dotenv-kotlin/commit/fc043bf))
* Update compositor.json via compositor.io ([753e4ca](https://github.com/cdimascio/dotenv-kotlin/commit/753e4ca))
* Update compositor.json via compositor.io ([8397a0e](https://github.com/cdimascio/dotenv-kotlin/commit/8397a0e))
* update new logo ([540cc86](https://github.com/cdimascio/dotenv-kotlin/commit/540cc86))
* update pom ([6a71ca4](https://github.com/cdimascio/dotenv-kotlin/commit/6a71ca4))
* Update README.md ([826caa3](https://github.com/cdimascio/dotenv-kotlin/commit/826caa3))
* Update README.md ([b4ff3a0](https://github.com/cdimascio/dotenv-kotlin/commit/b4ff3a0))
* Update README.md ([24d5466](https://github.com/cdimascio/dotenv-kotlin/commit/24d5466))
* Update README.md ([ef2d23e](https://github.com/cdimascio/dotenv-kotlin/commit/ef2d23e))



## <small>3.1.2 (2018-08-19)</small>

* add banner ([bc4a52c](https://github.com/cdimascio/dotenv-kotlin/commit/bc4a52c))
* Update compositor.json via compositor.io ([ae29438](https://github.com/cdimascio/dotenv-kotlin/commit/ae29438))
* Update compositor.json via compositor.io ([443d453](https://github.com/cdimascio/dotenv-kotlin/commit/443d453))
* update kotlin ver ([9d8864e](https://github.com/cdimascio/dotenv-kotlin/commit/9d8864e))
* update readme ([2098724](https://github.com/cdimascio/dotenv-kotlin/commit/2098724))
* Update README ([d1f0c53](https://github.com/cdimascio/dotenv-kotlin/commit/d1f0c53))



## <small>3.1.1 (2018-06-13)</small>

* improve error handling ([b2a3b35](https://github.com/cdimascio/dotenv-kotlin/commit/b2a3b35))
* provide link to simple dotenv maven example ([ba8386d](https://github.com/cdimascio/dotenv-kotlin/commit/ba8386d))
* rupdate readme ([9da4ad7](https://github.com/cdimascio/dotenv-kotlin/commit/9da4ad7))
* Update compositor.json via compositor.io ([1053f41](https://github.com/cdimascio/dotenv-kotlin/commit/1053f41))
* Update compositor.json via compositor.io ([c9eb38c](https://github.com/cdimascio/dotenv-kotlin/commit/c9eb38c))
* Update compositor.json via compositor.io ([8f8ba1d](https://github.com/cdimascio/dotenv-kotlin/commit/8f8ba1d))
* Update compositor.json via compositor.io ([55979c1](https://github.com/cdimascio/dotenv-kotlin/commit/55979c1))
* update readme ([dfb918a](https://github.com/cdimascio/dotenv-kotlin/commit/dfb918a))
* update readme ([75679af](https://github.com/cdimascio/dotenv-kotlin/commit/75679af))



## 3.1.0 (2018-03-28)

* add 3.1.0 pom ([be0a1f9](https://github.com/cdimascio/dotenv-kotlin/commit/be0a1f9))
* add contributing details ([d759690](https://github.com/cdimascio/dotenv-kotlin/commit/d759690))
* add coveralls dep ([018c489](https://github.com/cdimascio/dotenv-kotlin/commit/018c489))
* add test for filename using default dir ([c0214db](https://github.com/cdimascio/dotenv-kotlin/commit/c0214db))
* assets ([05fc07d](https://github.com/cdimascio/dotenv-kotlin/commit/05fc07d))
* create dotenv java tests ([0cc0342](https://github.com/cdimascio/dotenv-kotlin/commit/0cc0342))
* extract parser ([8293397](https://github.com/cdimascio/dotenv-kotlin/commit/8293397))
* extract reader and classpath helper ([3a458ad](https://github.com/cdimascio/dotenv-kotlin/commit/3a458ad))
* fix error message and update to 1.0.2 ([681bf81](https://github.com/cdimascio/dotenv-kotlin/commit/681bf81))
* fix issues with env precedence ([e2b04a7](https://github.com/cdimascio/dotenv-kotlin/commit/e2b04a7))
* fixes for v1.0.3 ([236ceb8](https://github.com/cdimascio/dotenv-kotlin/commit/236ceb8))
* implement idiomatic kotlin dsl for dotenv ([d52a6be](https://github.com/cdimascio/dotenv-kotlin/commit/d52a6be))
* implement travis build ([c006a29](https://github.com/cdimascio/dotenv-kotlin/commit/c006a29))
* improve .env loader ([de4534b](https://github.com/cdimascio/dotenv-kotlin/commit/de4534b))
* improve dotenv project artifacts and resources ([7efb1b1](https://github.com/cdimascio/dotenv-kotlin/commit/7efb1b1))
* integrate code coverage reporting ([a2375b1](https://github.com/cdimascio/dotenv-kotlin/commit/a2375b1))
* license ([b8e7233](https://github.com/cdimascio/dotenv-kotlin/commit/b8e7233))
* loader tweaks ([8649b6a](https://github.com/cdimascio/dotenv-kotlin/commit/8649b6a))
* provide support for android ([802b1b2](https://github.com/cdimascio/dotenv-kotlin/commit/802b1b2))
* repackage updates for v2.0.0 ([52595aa](https://github.com/cdimascio/dotenv-kotlin/commit/52595aa))
* simplify dotenv api interface ([bbbd286](https://github.com/cdimascio/dotenv-kotlin/commit/bbbd286))
* simplify loader and make all configuration optional ([878e02e](https://github.com/cdimascio/dotenv-kotlin/commit/878e02e))
* Update compositor.json ([ff8bb99](https://github.com/cdimascio/dotenv-kotlin/commit/ff8bb99))
* Update compositor.json ([1693b7d](https://github.com/cdimascio/dotenv-kotlin/commit/1693b7d))
* Update compositor.json via compositor.io ([48c6f07](https://github.com/cdimascio/dotenv-kotlin/commit/48c6f07))
* Update compositor.json via compositor.io ([5199fdf](https://github.com/cdimascio/dotenv-kotlin/commit/5199fdf))
* Update compositor.json via compositor.io ([554386b](https://github.com/cdimascio/dotenv-kotlin/commit/554386b))
* Update compositor.json via compositor.io ([bdd987b](https://github.com/cdimascio/dotenv-kotlin/commit/bdd987b))
* Update compositor.json via compositor.io ([b46f2e4](https://github.com/cdimascio/dotenv-kotlin/commit/b46f2e4))
* Update compositor.json via compositor.io ([7a5f2c9](https://github.com/cdimascio/dotenv-kotlin/commit/7a5f2c9))
* Update compositor.json via compositor.io ([a7120fe](https://github.com/cdimascio/dotenv-kotlin/commit/a7120fe))
* Update compositor.json via compositor.io ([b456ce4](https://github.com/cdimascio/dotenv-kotlin/commit/b456ce4))
* Update compositor.json via compositor.io ([91ebabf](https://github.com/cdimascio/dotenv-kotlin/commit/91ebabf))
* Update compositor.json via compositor.io ([077622d](https://github.com/cdimascio/dotenv-kotlin/commit/077622d))
* Update compositor.json via compositor.io ([79d55f6](https://github.com/cdimascio/dotenv-kotlin/commit/79d55f6))
* Update compositor.json via compositor.io ([23bfc4a](https://github.com/cdimascio/dotenv-kotlin/commit/23bfc4a))
* Update compositor.json via compositor.io ([e4721cb](https://github.com/cdimascio/dotenv-kotlin/commit/e4721cb))
* Update compositor.json via compositor.io ([87a047a](https://github.com/cdimascio/dotenv-kotlin/commit/87a047a))
* Update compositor.json via compositor.io ([1f654fe](https://github.com/cdimascio/dotenv-kotlin/commit/1f654fe))
* Update compositor.json via compositor.io ([085ede5](https://github.com/cdimascio/dotenv-kotlin/commit/085ede5))
* Update compositor.json via compositor.io ([3949b74](https://github.com/cdimascio/dotenv-kotlin/commit/3949b74))
* Update compositor.json via compositor.io ([442a203](https://github.com/cdimascio/dotenv-kotlin/commit/442a203))
* Update compositor.json via compositor.io ([6c7b48c](https://github.com/cdimascio/dotenv-kotlin/commit/6c7b48c))
* Update compositor.json via compositor.io ([1be85da](https://github.com/cdimascio/dotenv-kotlin/commit/1be85da))
* Update compositor.json via compositor.io ([9fc5a66](https://github.com/cdimascio/dotenv-kotlin/commit/9fc5a66))
* Update compositor.json via compositor.io ([a2b391b](https://github.com/cdimascio/dotenv-kotlin/commit/a2b391b))
* Update compositor.json via compositor.io ([81747f9](https://github.com/cdimascio/dotenv-kotlin/commit/81747f9))
* Update compositor.json via compositor.io ([903d35c](https://github.com/cdimascio/dotenv-kotlin/commit/903d35c))
* Update compositor.json via compositor.io ([9c37de5](https://github.com/cdimascio/dotenv-kotlin/commit/9c37de5))
* update contributing ([5319d92](https://github.com/cdimascio/dotenv-kotlin/commit/5319d92))
* update copyright ([aa31510](https://github.com/cdimascio/dotenv-kotlin/commit/aa31510))
* update faqs in readme ([06257c5](https://github.com/cdimascio/dotenv-kotlin/commit/06257c5))
* update kotlin ([5ce6451](https://github.com/cdimascio/dotenv-kotlin/commit/5ce6451))
* update license info ([3578631](https://github.com/cdimascio/dotenv-kotlin/commit/3578631))
* update pom ([064dea4](https://github.com/cdimascio/dotenv-kotlin/commit/064dea4))
* update pom ([0ade86b](https://github.com/cdimascio/dotenv-kotlin/commit/0ade86b))
* update readme ([298934b](https://github.com/cdimascio/dotenv-kotlin/commit/298934b))
* update readme ([dcd8813](https://github.com/cdimascio/dotenv-kotlin/commit/dcd8813))
* update readme ([66e9458](https://github.com/cdimascio/dotenv-kotlin/commit/66e9458))
* update readme ([e26d0db](https://github.com/cdimascio/dotenv-kotlin/commit/e26d0db))
* update readme ([60bd9a5](https://github.com/cdimascio/dotenv-kotlin/commit/60bd9a5))
* update readme ([dee4367](https://github.com/cdimascio/dotenv-kotlin/commit/dee4367))
* update readme ([f46a097](https://github.com/cdimascio/dotenv-kotlin/commit/f46a097))
* update readme ([718d6f1](https://github.com/cdimascio/dotenv-kotlin/commit/718d6f1))
* update readme ([e42b6fe](https://github.com/cdimascio/dotenv-kotlin/commit/e42b6fe))
* update readme ([d63b321](https://github.com/cdimascio/dotenv-kotlin/commit/d63b321))
* update readme ([af86575](https://github.com/cdimascio/dotenv-kotlin/commit/af86575))
* update readme ([e1343b4](https://github.com/cdimascio/dotenv-kotlin/commit/e1343b4))
* update readme ([b3ec3b1](https://github.com/cdimascio/dotenv-kotlin/commit/b3ec3b1))
* update readme ([8e1ffbd](https://github.com/cdimascio/dotenv-kotlin/commit/8e1ffbd))
* update readme ([b880383](https://github.com/cdimascio/dotenv-kotlin/commit/b880383))
* update readme ([fc56923](https://github.com/cdimascio/dotenv-kotlin/commit/fc56923))
* update readme ([67ef498](https://github.com/cdimascio/dotenv-kotlin/commit/67ef498))
* update readme ([6dd7051](https://github.com/cdimascio/dotenv-kotlin/commit/6dd7051))
* update readme ([b9f456f](https://github.com/cdimascio/dotenv-kotlin/commit/b9f456f))
* update readme ([5e06b1a](https://github.com/cdimascio/dotenv-kotlin/commit/5e06b1a))
* update readme ([f28691d](https://github.com/cdimascio/dotenv-kotlin/commit/f28691d))
* update readme ([b802d54](https://github.com/cdimascio/dotenv-kotlin/commit/b802d54))
* update readme ([e1711ec](https://github.com/cdimascio/dotenv-kotlin/commit/e1711ec))
* update readme ([1c254e2](https://github.com/cdimascio/dotenv-kotlin/commit/1c254e2))
* update readme ([4c8cd86](https://github.com/cdimascio/dotenv-kotlin/commit/4c8cd86))
* update readme ([da9a82b](https://github.com/cdimascio/dotenv-kotlin/commit/da9a82b))
* update readme ([9ddaacd](https://github.com/cdimascio/dotenv-kotlin/commit/9ddaacd))
* update readme ([e50818e](https://github.com/cdimascio/dotenv-kotlin/commit/e50818e))
* update readme ([5bbe467](https://github.com/cdimascio/dotenv-kotlin/commit/5bbe467))
* update readme ([d3f3f60](https://github.com/cdimascio/dotenv-kotlin/commit/d3f3f60))
* update readme ([7158e18](https://github.com/cdimascio/dotenv-kotlin/commit/7158e18))
* update readme ([250be4e](https://github.com/cdimascio/dotenv-kotlin/commit/250be4e))
* update readme ([05ddf20](https://github.com/cdimascio/dotenv-kotlin/commit/05ddf20))
* update readme ([3cc2375](https://github.com/cdimascio/dotenv-kotlin/commit/3cc2375))
* update readme ([2dd08e9](https://github.com/cdimascio/dotenv-kotlin/commit/2dd08e9))
* update README ([e3f8f0c](https://github.com/cdimascio/dotenv-kotlin/commit/e3f8f0c))
* update README ([1db8a25](https://github.com/cdimascio/dotenv-kotlin/commit/1db8a25))
* update README ([8037195](https://github.com/cdimascio/dotenv-kotlin/commit/8037195))
* update README ([51d0f35](https://github.com/cdimascio/dotenv-kotlin/commit/51d0f35))
* update README ([f771c38](https://github.com/cdimascio/dotenv-kotlin/commit/f771c38))
* update version and readme ([85f1d49](https://github.com/cdimascio/dotenv-kotlin/commit/85f1d49))
* upgrade kotlin ([057d250](https://github.com/cdimascio/dotenv-kotlin/commit/057d250))
* uppdate readme ([216c8b6](https://github.com/cdimascio/dotenv-kotlin/commit/216c8b6))
* uppdate readme ([0d79a25](https://github.com/cdimascio/dotenv-kotlin/commit/0d79a25))
* use kotlin apply in one test ([a797575](https://github.com/cdimascio/dotenv-kotlin/commit/a797575))
* v0.6.1 modifications ([7f3eebd](https://github.com/cdimascio/dotenv-kotlin/commit/7f3eebd))



## <small>0.6.1 (2017-11-25)</small>

* add readme ([477facd](https://github.com/cdimascio/dotenv-kotlin/commit/477facd))
* initial version ([429a517](https://github.com/cdimascio/dotenv-kotlin/commit/429a517))
* support use of operator modifier ([520746b](https://github.com/cdimascio/dotenv-kotlin/commit/520746b))
* update readme ([76c7e67](https://github.com/cdimascio/dotenv-kotlin/commit/76c7e67))
* update readme ([0ec3b29](https://github.com/cdimascio/dotenv-kotlin/commit/0ec3b29))



