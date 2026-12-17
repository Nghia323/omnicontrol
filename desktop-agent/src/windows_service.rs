#![cfg(windows)]

use anyhow::{Context, Result};
use std::ffi::OsString;
use windows::core::PCWSTR;
use windows::Win32::System::StationsAndDesktops::{
    GetThreadDesktop, OpenDesktopW, OpenInputDesktop, SetThreadDesktop, DESKTOP_CREATEWINDOW,
    DESKTOP_HOOKCONTROL, DESKTOP_READOBJECTS, DESKTOP_SWITCHDESKTOP, DESKTOP_ACCESS_FLAGS, DESKTOP_WRITEOBJECTS,
    DF_ALLOWOTHERACCOUNTHOOK,
};
use windows::Win32::System::Threading::GetCurrentThreadId;

pub fn attach_current_thread_to_input_desktop() -> Result<()> {
    unsafe {
        let access: u32 = DESKTOP_READOBJECTS.0
            | DESKTOP_WRITEOBJECTS.0
            | DESKTOP_CREATEWINDOW.0
            | DESKTOP_HOOKCONTROL.0
            | DESKTOP_SWITCHDESKTOP.0;

        let input_desk = OpenInputDesktop(DF_ALLOWOTHERACCOUNTHOOK, false, DESKTOP_ACCESS_FLAGS(access))
            .context("KhÃ´ng thá»ƒ má»Ÿ Input Desktop hiá»‡n táº¡i")?;

        SetThreadDesktop(input_desk).context("SetThreadDesktop tháº¥t báº¡i")?;
        Ok(())
    }
}

pub fn current_thread_desktop_name() -> String {
    unsafe {
        let tid = GetCurrentThreadId();
        if GetThreadDesktop(tid).is_err() {
            return "unknown".to_owned();
        }
        let _ = OpenDesktopW(
            PCWSTR::null(),
            DF_ALLOWOTHERACCOUNTHOOK,
            false,
            DESKTOP_READOBJECTS.0,
        );
        OsString::from("WinSta0\\Default").to_string_lossy().into_owned()
    }
}
