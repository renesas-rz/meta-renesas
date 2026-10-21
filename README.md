# meta-renesas

This is a Yocto build layer(version:scarthgap) that provides support for the RZ/G2 Group of 64bit Arm-based MPUs from Renesas Electronics.
Currently the following boards and MPUs are supported:

- Board: RZG2L SMARC Evaluation Kit / MPU: R9A07G044L (RZ/G2L)
- Board: RZG2LC SMARC Evaluation Kit / MPU: R9A07G044C (RZ/G2LC)
- Board: RZG2UL SMARC Evaluation Kit / MPU: R9A07G043U (RZ/G2UL)
- Board: RZV2L SMARC Evaluation Kit / MPU: R9A07G054L (RZ/V2L)
- Board: RZV2H Development Evaluation Kit / MPU: R9A09G057H (RZ/V2H)
- Board: RZG3E Evaluation Board Kit / MPU: R9A09G047E57 (RZ/G3E)
- Board: RZG3S SMARC Evaluation Kit / MPU: R9A08G045 (RZ/G3S)
- Board: RZT2H Evaluation Board Kit / MPU: R9A09G077 (RZ/T2H)
- Board: RZN2H Evaluation Board Kit / MPU: R9A09G087 (RZ/N2H)
- Board: RZV2N Evaluation Kit / MPU: R9A09G056 (RZ/V2N)
- Board: RZG3L SMARC Evaluation Kit / MPU: R9A08G046 (RZ/G3L)
- Board: RZT2N Evaluation Board Kit / MPU: R9A07G076 (RZ/T2N)

## Patches

To contribute to this layer you should email patches to renesas-rz@renesas.com. Please send .patch files as email attachments, not embedded in the email body.

## Dependencies

This layer (compatible with Yocto Scarthgap) depends on the following specific revisions:

**poky:**
- URL: `https://git.yoctoproject.org/poky`
- Branch: `scarthgap`
- Revision: `bb98354685781296e3b3737e7762412100f359c2`
- (Tag: `yocto-5.0.19`)

**meta-arm:**
- URL: `https://git.yoctoproject.org/meta-arm`
- Branch: `scarthgap`
- Revision: `a81c19915b5b9e71ed394032e9a50fd06919e1cd`
- (Tag: `yocto-5.0.3`)

**meta-openembedded:**
- URL: `https://github.com/openembedded/meta-openembedded.git`
- Branch: `scarthgap`
- Revision: `ef3df29f2cfca6a9513b51ebcdccf82b6c8a836f`

**meta-virtualization (for Docker):**
- URL: `https://git.yoctoproject.org/git/meta-virtualization`
- Branch: `scarthgap`
- Revision: `f851f730ec415d266bfe0c5941c228a63a896298`

## Build Instructions

### Build Yocto BSP

Assume that $WORK is the current working directory.
The following instructions require a Poky installation (or equivalent).

Below git configuration is required:
```bash
    $ git config --global user.email "you@example.com"
    $ git config --global user.name "Your Name"
```

To download Multimedia and Graphics library and related Linux drivers, please contact Renesas 's Customer Sevice. 
Graphic drivers are required for Wayland. Multimedia drivers are optional.
After downloading the proprietary package, please decompress them then put meta-rz-features folder at $WORK directory,
alongside poky, meta-arm, etc. (e.g., $WORK/meta-rz-features).

Currently, Scarthgap can support 3 different versions is VLP v4.0.x, VLP v5.0.x and BSP Plus with below information.

**1. VLP v4.0.x (kernel v6.1-cip):**
| VLP Version | Tag       | Target                        |Notes           |
| :---------- | :-------- | :---------                    |:-------------- |
| 4.0.0       | BSP-4.0.0 | RZ/G2L,LC                     |Initial version |
| 4.0.1       | BSP-4.0.1 | RZ/G2L,LC,UL, RZ/V2L, RZ/G3S  |                |
| 4.0.2       | BSP-4.0.2 | RZ/G2L,LC,UL, RZ/V2L, RZ/G3S, RZ/V2H, RZ/V2N, RZ/G3E  |                |

**2. VLP v5.0.x (kernel v6.12-cip):**
| VLP Version | Tag       | Target          |Notes           |
| :---------- | :-------- | :---------      |:-------------- |
| 5.0.0       | BSP-5.0.0 | RZ/T2H, RZ/N2H  |                |
| 5.0.1       | BSP-5.0.1 | RZ/G2L,LC,UL, RZ/V2L, RZ/G3S, RZ/V2H, RZ/V2N, RZ/G3E, RZ/T2H, RZ/N2H  |                |

**3. BSP Plus (kernel v6.12-cip):**
| BSP Plus Version | Tag                | Target                                           |Notes           |
| :--------------- | :----------------- | :------------------------------------------------|:-------------- |
| 3.0              | BSP-5.0.0	        | RZ/G2L, RZ/G2LC, RZ/G2UL, RZ/G3S, RZ/T2H, RZ/T2N, RZ/N2H, RZ/G3L |                |

**Note on Versioning:** The VLP versioning scheme indicates that higher numbers represent newer releases (e.g., VLP v4.0.2 is newer than VLP v4.0.0).

You can obtain the complete Yocto build environment from Renesas, or download the public Yocto Project source layers to prepare the build environment as shown below. Ensure you checkout the specific revisions listed in the "Dependencies" section.
```bash
    $ cd $WORK # Ensure you are in your working directory
    $ git clone https://git.yoctoproject.org/poky
    $ cd poky
    $ git checkout bb98354685781296e3b3737e7762412100f359c2
    $ cd ..
    $
    $ git clone https://git.yoctoproject.org/meta-arm
    $ cd meta-arm
    $ git checkout a81c19915b5b9e71ed394032e9a50fd06919e1cd
    $ cd ..
    $
    $ git clone https://github.com/openembedded/meta-openembedded.git
    $ cd meta-openembedded
    $ git checkout ef3df29f2cfca6a9513b51ebcdccf82b6c8a836f
    $ cd ..
    $
    $ git clone  https://github.com/renesas-rz/meta-renesas.git
    $ cd meta-renesas
    $ git checkout <tag>
    $ cd ..
    $
    $ git clone  https://git.yoctoproject.org/git/meta-virtualization
    $ cd meta-virtualization
    $ git checkout f851f730ec415d266bfe0c5941c228a63a896298
    $ cd ..
```

Replace the \<tag\> with the latest tag. 

The BSP can be built default normally: copy the template files to build folder, manually modifying *bblayer.conf*, *local.conf*
files then using bitbake to build the image. Or you can do the steps below:

- Initialize a build using the 'oe-init-build-env' script in Poky and point TEMPLATECONF to platform conf path. e.g.:
   ```bash
   $ TEMPLATECONF=$PWD/meta-renesas/meta-rz-distro/conf/templates/<bsp-template>/ source poky/oe-init-build-env build
   ```
<bsp-template> is the specific template folder for each type of BSP, selected based on the kernel version:
|     BSP     | KERNEL |  bsp-template    |
| :---------: | :----: |  :----------:    |
| VLP v4.0.x  | v6.1   | kernel-6.1-conf  |
| VLP v5.0.x  | v6.12  | kernel-6.12-conf |
| BSP Plus    | v6.12  | kernel-6.12-conf |


- To build optional features (Docker, Codec, or Graphics), you can use "bitbake-layers add-layer" from within the build directory:
   ```bash
   # For Docker
   $ bitbake-layers add-layer ../meta-openembedded/meta-networking
   $ bitbake-layers add-layer ../meta-openembedded/meta-filesystems
   $ bitbake-layers add-layer ../meta-virtualization

   # For Codec (requires meta-rz-features, see "Download Proprietary Drivers")
   $ bitbake-layers add-layer ../meta-rz-features/meta-rz-codecs

   # For Graphics (requires meta-rz-features, see "Download Proprietary Drivers")
   $ bitbake-layers add-layer ../meta-rz-features/meta-rz-graphics

   ```

- Build the target file system image using bitbake:
   ```bash
    # Replace <board> with your target board (e.g., smarc-rzg2l)
    # Replace <target> with your desired image type (e.g., minimal, weston)
    $ MACHINE=<board> bitbake core-image-<target>
   ```
Example: MACHINE=smarc-rzg2l bitbake core-image-weston
\<platform\>  (often synonymous with MPU series for configuration) and \<board\> can be selected from below table:

| Renesas MPU | Platform |    Board     | Target         |
| :---------: | :------: | :----------: |:----------:    |
|   RZ/G2L    |  rzg2l   | smarc-rzg2l  |minimal, weston |
|   RZ/G2LC   |  rzg2l   | smarc-rzg2lc |minimal, weston |
|   RZ/G2UL   |  rzg2l   | smarc-rzg2ul |minimal, weston |
|   RZ/V2L    |  rzv2l   | smarc-rzv2l  |minimal, weston |
|   RZ/G3S    |  rzg3s   | smarc-rzg3s  |minimal         |
|   RZ/V2H    |  rzv2h   | rzv2h-evk    |minimal, weston |
|   RZ/G3E    |  rzg3e   | smarc-rzg3e  |minimal, weston |
|   RZ/T2H    |  rzt2h   | rzt2h-evk    |minimal         |
|   RZ/N2H    |  rzt2h   | rzn2h-evk    |minimal         |
|   RZ/V2N    |  rzv2n   | rzv2n-evk    |minimal, weston |
|   RZ/G3L    |  rzg3l   | smarc-rzg3l  |minimal, weston |
|   RZ/T2N    |  rzt2n   | rzt2n-dev	|minimal	 |

After completing the images for the target machine will be available in the output
directory _'tmp/deploy/images/\<board name\>'_.

Images generated:
* Image (generic Linux Kernel binary image file)
* DTB for target machine
* core-image-\<target\>-\<board name\>.tar.bz2 (rootfs tar+bzip2)
* core-image-\<target\>-\<board name\>.ext4  (rootfs ext4 format)
* core-image-\<target\>-\<board name\>.wic.gz  (rootfs wic gz format)
* core-image-\<target\>-\<board name\>.wic.bmap  (rootfs wic block map format)

### Build BSP SDK

Use bitbake -c populate_sdk for generating the toolchain SDK. For example, to build an SDK for core-image-weston on a specific <board>:

```bash
    # For a 64-bit target SDK (aarch64) based on core-image-weston:
    $ bitbake core-image-weston -c populate_sdk
```
The SDK installer script can be found in the output directory _'tmp/deploy/sdk'_

It will be named similarly to: _'rz-vlp-glibc-x86_64-core-image-weston-cortexa55-<board-name>-toolchain-<version>.sh'_

**Usage of toolchain SDK:**
Install the SDK to the default location: _/opt/poky/<version>_
For 64-bit target SDK:
```bash
    $ sh rz-vlp-glibc-x86_64-core-image-weston-cortexa55-smarc-rzg2l-toolchain-5.0.8.sh
```

To use the 64-bit application development environment, source the environment script (adjust path if you installed elsewhere or if <version> differs):
```bash
    $ source /opt/poky/<version>/environment-setup-cortexa55-poky-linux
```

### Build configs

It is possible to change some build configs by modifying your _local.conf_ file (usually $WORK/build/conf/local.conf):
* **Realtime Linux:** To build with the PREEMPT_RT Linux kernel, ensure the following line is present and uncommented in _local.conf_:
  For kernel v6.1:
  ```
  PREFERRED_PROVIDER_virtual/kernel = "linux-renesas-rt"
  PREFERRED_VERSION_linux-renesas-rt = "6.1%"
  ```

  For kernel v6.12:
  ```
  PREFERRED_PROVIDER_virtual/kernel = "linux-renesas-rt"
  PREFERRED_VERSION_linux-renesas-rt = "6.12%"
  ```

* **Docker:** To include Docker support in your image, ensure the following line is present and uncommented in _local.conf_:
  ```
  DISTRO_FEATURES:append = " virtualization docker"
  ```

* **ARMv8 Crypto:** Some SoCs enable/disable the ARMv8 crypto extension in `TUNE_FEATURES` by default.

  To include crypto support, ensure the following line is present and uncommented in _local.conf_:
  ```
  TUNE_FEATURES:append = " crypto"
  ```
  Or remove crypto support, ensure the following line is present and uncommented in _local.conf_:
  ```
  TUNE_FEATURES:remove = " crypto"
  ```

## Using kas tool to build BSP

Kas provides an easy mechanism to set up and build Yocto BSP projects.
For kas's user guide, how to install kas..., please refer to: https://kas.readthedocs.io/en/latest/userguide.html.
For command-line usage and kas environment variables, please also refer to the user guide.

Assume $KAS_WORK_DIR is the path of the kas working directory (defaults to the current working directory if not set).

### How to build with kas command

**Step 1: Clone meta-renesas in KAS_WORK_DIR**

KAS_WORK_DIR is the path of the kas work directory, current working directory is the default.
Run the below commands to clone meta-renesas and check out corresponding tag.

```bash
    $ cd ${KAS_WORK_DIR}
    $ git clone  https://github.com/renesas-rz/meta-renesas.git
    $ cd meta-renesas
    $ git checkout <tag>
    $ cd ..
```

**Step 2: Config and build the BSP**

Run the "kas build" command, pointing to the appropriate YAML configuration files within the meta-renesas directory

```bash
    $ kas build meta-renesas/kas/base.yml:meta-renesas/kas/machines/smarc-rzg2l.yml:meta-renesas/kas/images/core-image-weston.yml
```

To specify a download directory, you can use this command instead: 
```bash
    $ DL_DIR=<download-directory-path> kas build meta-renesas/kas/base.yml:meta-renesas/kas/machines/smarc-rzg2l.yml:meta-renesas/kas/images/core-image-weston.yml
```

### How to build with kas-container command

This method uses a containerized environment for the build.

**Step 1: Clone meta-renesas in KAS_WORK_DIR**

```bash
    $ cd ${KAS_WORK_DIR}
    $ git clone  https://github.com/renesas-rz/meta-renesas.git
    $ cd meta-renesas
    $ git checkout <tag>
    $ cd ..
```

**Step 2: Config and build the BSP**

```bash
    $ kas-container build meta-renesas/kas/base.yml:meta-renesas/kas/machines/smarc-rzg2l.yml:meta-renesas/kas/images/core-image-weston.yml
```
Note: Some devices are supported in many BSP version. For example, RZ/G2L board are supported in both VLP v4 and BSP Plus, but with different
kernel version. Please select the proper kernel version with yml files in kas/misc folder!

### How to build with kas menu

The kas menu command allows for interactive configuration, typically based on _Kconfig_ files if provided by the kas setup.

**Step 1: Clone meta-renesas in KAS_WORK_DIR**

```bash
    $ cd ${KAS_WORK_DIR}
    $ git clone  https://github.com/renesas-rz/meta-renesas.git
    $ cd meta-renesas
    $ git checkout <tag>
    $ cd .. 
```

**Step 2: Launch kas menu**

The kas menu command targets a _Kconfig_ file in the folder _meta-renesas_.
```bash
    $ kas menu meta-renesas/Kconfig
```

When the menu appears, continue to select the expected configuration(machine, image, docker option...).
Then push "Save & Build" button to save the current configuration and build the image. The default build folder is
*${KAS_WORK_DIR}/build*.

With kas menu, you also can use it to change the configuration when building with kas or kas container.
Just run the menu, re-configuration, push "Save & Exit" button, exit the menu and rebuild.
