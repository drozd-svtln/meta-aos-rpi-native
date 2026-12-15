#!/bin/sh
set -eu

BOOT_MNT="/run/aos-boot-firstrun"
BOOT_DEV="/dev/mmcblk0p1"

mkdir -p "/debug"
echo "Debug !!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!"
echo "aos-firstrun-user: invoked" > /dev/kmsg 2>/dev/null || true


if [ ! -b "$BOOT_DEV" ]; then
    echo "aos-firstrun-user: $BOOT_DEV is not a block device" > /dev/kmsg 2>/dev/null || true
    exit 0
fi

echo "Debug !!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!"

mkdir -p "$BOOT_MNT"
mount -t auto "$BOOT_DEV" "$BOOT_MNT"

echo "Debug !!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!"

if [ -f "$BOOT_MNT/firstrun.sh" ]; then
    echo "Adding user provided by Raspberry Pi Imager..."
    output=$(sed -n "s/.*userconf '\(.*\)' '\(.*\)'.*/\1 \2/p" "$BOOT_MNT/firstrun.sh")
    user=$(printf '%s\n' "$output" | awk '{print $1}')
    password=$(printf '%s\n' "$output" | awk '{print $2}')

    if [ -n "$user" ] && [ -n "$password" ]; then
        sed -i "s/^aos:/$user:/; s|/home/aos|/home/$user|" /etc/passwd
        escaped_password=$(printf '%s\n' "$password" | sed 's/[&/\]/\\&/g')
        sed -i "s/^aos:[^:]*/$user:$escaped_password/" /etc/shadow
        sed -i "s/\baos\b/$user/g" /etc/group
        if [ -d /home/aos ]; then
            mv /home/aos "/home/$user"
        fi
        rm -f "$BOOT_MNT/firstrun.sh"
    else
        echo "No valid user found"
    fi
fi

umount "$BOOT_MNT" 2>/dev/null || true
