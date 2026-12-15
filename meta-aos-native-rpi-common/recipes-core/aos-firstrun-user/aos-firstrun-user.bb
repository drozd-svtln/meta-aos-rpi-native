SUMMARY = "Aos RPi first-boot user setup from firstrun.sh"
LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/Apache-2.0;md5=89aea4e17d99a7cacdbeed46a0096b10"

inherit systemd

SRC_URI = " \
    file://aos-firstrun-user.sh \
    file://aos-firstrun-user.service \
"

S = "${UNPACKDIR}"

SYSTEMD_PACKAGES = "${PN}"
SYSTEMD_SERVICE:${PN} = "aos-firstrun-user.service"
SYSTEMD_AUTO_ENABLE:${PN} = "enable"

do_install() {
    install -d ${D}${libexecdir}
    install -m 0755 ${UNPACKDIR}/aos-firstrun-user.sh ${D}${libexecdir}/aos-firstrun-user.sh

    install -d ${D}${systemd_system_unitdir}
    install -m 0644 ${UNPACKDIR}/aos-firstrun-user.service ${D}${systemd_system_unitdir}/aos-firstrun-user.service
}

do_install:append() {
    install -d ${D}${sysconfdir}/systemd/system/kernel-command-line.target.wants
    ln -sf ${systemd_system_unitdir}/aos-firstrun-user.service \
        ${D}${sysconfdir}/systemd/system/kernel-command-line.target.wants/aos-firstrun-user.service
}

FILES:${PN} += " \
    ${libexecdir}/aos-firstrun-user.sh \
    ${systemd_system_unitdir}/aos-firstrun-user.service \
"
RDEPENDS:${PN} += "util-linux-mount sed gawk"
