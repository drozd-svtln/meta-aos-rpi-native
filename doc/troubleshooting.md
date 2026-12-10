# Troubleshooting

## Remote access

AosEdge has SSH server enabled. Once the device IP is determined, it can be accessed using an SSH client. See
[Connect to an SSH server](https://www.raspberrypi.com/documentation/computers/remote-access.html#connect-to-an-ssh-server)
document for details.

## Retrieving system logs

You can review AosEdge and system logs using the systemd journal. Run the following command to investigate potential
issues:

```console
journalctl
```
