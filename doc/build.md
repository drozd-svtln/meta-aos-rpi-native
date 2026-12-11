# Manual build

## Requirements

1. Ubuntu 22.0+ or any other Linux distribution which is supported by Poky/OE.

2. Development packages for Yocto. Refer to [Yocto manual](<https://docs.yoctoproject.org/brief-yoctoprojectqs/index.html#build-host-packages>).

3. Install `curl`:

   ```console
   sudo apt install curl
   ```

4. Some Linux distribution may require `lz4`: `sudo apt install lz4` on Ubuntu.

5. You need `Moulin` of version 0.21 or newer installed in your PC. Recommended way is to install it for your user only:

   ```console
   pip3 install --user git+https://github.com/xen-troops/moulin
   ```

   Make sure that your `PATH` environment variable includes `${HOME}/.local/bin`.

6. Ninja build system:

   ```console
   sudo apt install ninja-build
   ```

## Fetch

You can fetch/clone this whole repository, but you actually only need one file from it: `aos-rpi-native.yaml`.
During the build `moulin` will fetch this repository again into `yocto/` directory. So, to reduce possible confuse,
we recommend to download only `aos-rpi-native.yaml`:

```console
curl -O https://raw.githubusercontent.com/aosedge/meta-aos-rpi-native/main/aos-rpi-native.yaml
```

## Build

Moulin is used to generate Ninja build file: `moulin aos-rpi-native.yaml`. This project provides number of additional
parameters. You can check them with`--help-config` command line option:

```console
moulin aos-rpi-native.yaml --help-config

usage: moulin aos-rpi-native.yaml [--MACHINE {rpi5}] [--NODE_TYPE {single,main,secondary}] [--DEBUG_TWEAKS {disabled,enabled}] [--OS_ROOT {usb,nvme}]
                           [--SELINUX {enabled,permissive,disabled}] [--WITH_BENCHMARK {yes,no}] [--WITH_FASTDDS {yes,no}] [--DEVELOP {yes,no}] [--CACHE_LOCATION {outside,inside}]

Config file description: AosCore build for Raspberry Pi 5 (Native / Non-Xen)

options:
  --MACHINE {rpi5}      Raspberry Pi machine (default: rpi5)
  --NODE_TYPE {single,main,secondary}
                        Node type to build (default: single)
  --DEBUG_TWEAKS {disabled,enabled}
                        Allow configure build with debug-tweaks. (default: disabled)
  --OS_ROOT {usb,nvme}  OS root device (default: usb)
  --SELINUX {enabled,permissive,disabled}
                        Enables SELinux (default: disabled)
  --WITH_BENCHMARK {yes,no}
                        Enable benchmark tools (default: no)
  --WITH_FASTDDS {yes,no}
                        Enable Fast DDS (default: no)
  --DEVELOP {yes,no}    Build development version (default: no)
  --CACHE_LOCATION {outside,inside}
                        Indicated where cache and downloads are stored: inside build dir or outside. (default: outside)
```

* `MACHINE` - specifies Raspberry machine type. Currently only `rpi5` is supported;

* `NODE_TYPE` - specifies the node type to build: `single` - single node,
   `main` - main node, `secondary` - secondary node (`main` and `secondary` node types are used for multinode setup).
   By default, `single` node is built;

* `DEBUG_TWEAKS` - allows to configure build with debug-tweaks. Also it enables user root without password. By default,
   it is disabled.

* `OS_ROOT` - specifies the root device type: `usb` - USB device, `nvme` - NVMe device. By default, `usb` is used.

* `SELINUX` - enables SELinux security in Linux. Currently, not fully implemented and disabled by default.

* `WITH_DISK_INTEGRITY` - specifies to protect Aos disks with dm-integrity: `workdirs`, `storages` and `states` on the
   main node, `workdirs` on the secondary node. Changing this option requires provisioning the device again: a rootfs
   update doesn't change the format of the existing disks.

* `WITH_BENCHMARK` - enables benchmark tools. By default, it is disabled.

* `WITH_FASTDDS` - specifies to include Fast DDS and the discovery server into the build. They are added on the main
   node only.

* `DEVELOP` - specifies to build development version of the image.

* `CACHE_LOCATION` - indicated where cache and downloads are stored: inside build dir or outside.

After performing moulin command with desired configuration, it will generate `build.ninja` with all necessary build
targets.

The moulin yaml file contains two target for different block devices:

* `boot-%{NODE_TYPE}-%{OS_ROOT}` - contains boot partition and Dom0 zephyr partition;
* `rootfs-%{NODE_TYPE}-%{OS_ROOT}` - contains rootfs partitions of DomD and other guest domains.

The configuration depends on `NODE_TYPE` and `OS_ROOT` options.

### Build install image for usb single node

```console
moulin aos-rpi-native.yaml --NODE_TYPE=single --OS_ROOT=usb
ninja install-single-usb.img
```

### Build install image for NVMe single node

```console
moulin aos-rpi-native.yaml --NODE_TYPE=single --OS_ROOT=nvme
ninja install-single-nvme.img
```

## Flash install image

```console
sudo dd if=install-single-usb.img of=/dev/<sd-dev> bs=4M status=progress
```

or

```console
sudo dd if=install-single-nvme.img of=/dev/<sd-dev> bs=4M status=progress
```

**NOTE:** Be sure to identify correctly `<sd-dev>` which is usually `sda`. For SD-card identification
Plug/unplug SD-card and check `/dev/` for devices added/removed.

**NOTE:** Ensure existing SD-card partitions unmounted if auto-mount is enabled.

## Build layers

To build example Aos layers use the following command:

```console
ninja layers
```

Aos layers will be located in `output/layers` folder.

## Build FOTA

To build FOTA input the next commands depends on FOTA type:

For full rootfs update:

```console
ninja fota-full
```

For incremental rootfs update:

```console
ninja fota-incremental
```

FOTA bundles will be located in `output/fota` folder.
