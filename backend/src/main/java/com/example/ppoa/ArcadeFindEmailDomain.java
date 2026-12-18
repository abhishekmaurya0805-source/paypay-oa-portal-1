package com.example.ppoa;

/** Arcade Intro: the part of an email address after the last '@'. */
public final class ArcadeFindEmailDomain {
    private ArcadeFindEmailDomain() {}

    public static String solve(String address) {
        int lastAt = address.lastIndexOf('@'); // quoted local parts may contain extra '@'
        return address.substring(lastAt + 1);
    }
}
