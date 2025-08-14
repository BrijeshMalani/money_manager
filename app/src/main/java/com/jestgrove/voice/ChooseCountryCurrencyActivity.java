package com.jestgrove.voice;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.provider.Settings;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.facebook.shimmer.ShimmerFrameLayout;
import com.jestgrove.voice.Adapter.AdapterChooseCurrencyList;
import com.jestgrove.voice.G_ADMob.SlotsAdmob;
import com.jestgrove.voice.utils.Check_Internet;
import com.jestgrove.voice.utils.Common;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class ChooseCountryCurrencyActivity extends AppCompatActivity {
    Check_Internet check_internet = new Check_Internet(ChooseCountryCurrencyActivity.this);
    TextView Name, Symbol, next;
    ShimmerFrameLayout shimmer_view_container;
    FrameLayout unifiedNative;
    SlotsAdmob ads;

    @Override
    protected void onResume() {
        check_internet.check_internet();
        super.onResume();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Objects.requireNonNull(getSupportActionBar()).hide();
        setContentView(R.layout.activity_choose_country_currency);
        Name = findViewById(R.id.Name);
        Symbol = findViewById(R.id.Symbol);
        next = findViewById(R.id.next);
        shimmer_view_container = findViewById(R.id.shimmer_view_container);
        unifiedNative = findViewById(R.id.unifiedNative);
        String androidId = DeviceUtils.getAndroidDeviceId(this);
        Log.d("ANDROID_ID", "Device ID: " + androidId);
        Common.DeviceId = androidId;
        ads = new SlotsAdmob();
        if (Common.noads != 0) {
            ads.loadNativeAd(ChooseCountryCurrencyActivity.this, unifiedNative, shimmer_view_container);
        }
        if (Common.noads == 0) {
            shimmer_view_container.setVisibility(View.GONE);
        }
        RecyclerView rcv_currency_list = findViewById(R.id.rcv_currency_list);
        rcv_currency_list.setLayoutManager(new LinearLayoutManager(this));
        // Prepare the country list
        List<String> countryName = new ArrayList<>();
        countryName.add("AED-UAE(DH)");
        countryName.add("AFN-Afghanistan Afghani(Afs)");
        countryName.add("ALL-Armenia(Lek)");
        countryName.add("AMD-Armenia(AMD)");
        countryName.add("AOA-Angola(Kz)");
        countryName.add("AUD-Australia(AU$)");
        countryName.add("AWG-Aruba(Afl.)");
        countryName.add("AZN-Azerbaijan(AZN)");
        countryName.add("BAM-Bosnia and Herzegovina(KM)");
        countryName.add("BBD-Barbados (Bds$)");
        countryName.add("BDT-Bangladesh(৳)");
        countryName.add("BGN-Bulgaria(LV)");
        countryName.add("BHD-Bahrin(BD)");
        countryName.add("BND-Brunnei(B$)");
        countryName.add("BOB-Bolivia(Bs)");
        countryName.add("BRL-Brazil(R$)");
        countryName.add("Botswana(P)");
        countryName.add("BYN-Beralu(Br)");
        countryName.add("BZD-Belize(BZ$)");
        countryName.add("CAD-Canada(CA$)");
        countryName.add("CDF-Congo(FC)");
        countryName.add("CHF-Switzerland(CHF)");
        countryName.add("CLP-Chile(CLP$)");
        countryName.add("CNY-China(CN¥)");
        countryName.add("COP-Colombia(COL$)");
        countryName.add("CRC-Costa Rice(₡)");
        countryName.add("CUC-Cuba(CUC)");
        countryName.add("CUP-Cuba($MN)");
        countryName.add("CZK-Czech(KC)");
        countryName.add("DKK-Denmark(DK)");
        countryName.add("DOP-Dominican Republic(RD$)");
        countryName.add("DZD-Algeria(دج)");
        countryName.add("EGP-Egypt(E£)");
        countryName.add("ETB-Ethioia(Br)");
        countryName.add("EUR-Eutope(€)");
        countryName.add("FJD-Fiji(Fj$)");
        countryName.add("GBP-The United Kingdon(£)");
        countryName.add("GEL-Georgia(₾)");
        countryName.add("GHS-Ghana(₵)");
        countryName.add("GTQ-Guatemala(Q)");
        countryName.add("HKD-Hong kong(HK$)");
        countryName.add("HNL-Honduras(L)");
        countryName.add("HRK-Croatia(kn)");
        countryName.add("HUF-Hungary(Ft)");
        countryName.add("IDR-Indonesia(Rp)");
        countryName.add("ILS-Israel(₪)");
        countryName.add("INR-India(₹)");
        countryName.add("IQD-Iraq(ع.د)");
        countryName.add("IRR-Iranian(IRR)");
        countryName.add("ISK-Iceland(Ikr)");
        countryName.add("JMD-Jamaica(j$)");
        countryName.add("JPY-Japan(JP¥)");
        countryName.add("JOD-JORDAN(jD)");
        countryName.add("KES-Kenya(KSh)");
        countryName.add("KGS-Kyrgyzstan(som)");
        countryName.add("KHR-Combodia(៛)");
        countryName.add("KRW-Korea(₩)");
        countryName.add("KWD-Kuwait(د.ك)");
        countryName.add("KYD-Caymman isaland(KYD)");
        countryName.add("KZT-Kazakhstan(₸)");
        countryName.add("LAK-Laos(₭)");
        countryName.add("LBP-Lebanon(L£)");
        countryName.add("LKR-Sri Lanka(Rs.)");
        countryName.add("LYD-Libyan(LD)");
        countryName.add("MAD-Morocco(MAD)");
        countryName.add("MDL-Moldova(MDL)");
        countryName.add("MKD-Macedonia(денари)");
        countryName.add("MMK-Myanmar(K)");
        countryName.add("MNT-Mongol(₮)");
        countryName.add("MOP-Macau(MOP$)");
        countryName.add("MUR-Mauritius(MUR)");
        countryName.add("MVR-Maldives(Rf)");
        countryName.add("MXN-Mexico(Mex$)");
        countryName.add("MYR-Malaysia(RM)");
        countryName.add("MZN-Mozambique(MT)");
        countryName.add("NAD-Namibia(N$)");
        countryName.add("NGN-Nigeria(₦)");
        countryName.add("NIO-Nicaragua(C$)");
        countryName.add("NOK-Norway(KR)");
        countryName.add("NPR-Nepal(Rs)");
        countryName.add("NTD-Taiwan(NT$)");
        countryName.add("NZD-NewZeeland(NZ$)");
        countryName.add("OMR-Oman(. ر.ع)");
        countryName.add("PEN-peru(S/.)");
        countryName.add("PGK-Papua New Guinea(PGK)");
        countryName.add("PHP-Philipinas(₱)");
        countryName.add("PKR-Pakistan(Rs)");
        countryName.add("PLN-Poland(zł)");
        countryName.add("PYG-Paraguay(₲)");
        countryName.add("QAR-Qatar(QR)");
        countryName.add("RSD-Serbia(РСД)");
        countryName.add("RON-Rumania(Lei)");
        countryName.add("RUB-Russia(руб)");
        countryName.add("RWF-Rwanda(Rwf)");
        countryName.add("SAR-Saudi Arabia(﷼)");
        countryName.add("SEK-Sweden(kr)");
        countryName.add("SDG-Sudan(SD)");
        countryName.add("SGD-Singapore(S$)");
        countryName.add("SRD-suriname(Sr$)");
        countryName.add("SYP-Syria(LS)");
        countryName.add("TJS-Tajikistan(SM)");
        countryName.add("THB-Thailand(฿)");
        countryName.add("TND-Tunisia(دينار)");
        countryName.add("TRY-Turkey(₺)");
        countryName.add("TTD-Trinidad and Tobago(TT$)");
        countryName.add("TWD-Taiwan(TW$)");
        countryName.add("TZS-Tanzania(/=)");
        countryName.add("UAH-Ukrain(₴)");
        countryName.add("UGX-Uganda(USh)");
        countryName.add("USD-USA(US$)");
        countryName.add("UYU-Uruguay(U$)");
        countryName.add("UZS-Uzbekistan(UZS)");
        countryName.add("VED-Venezuela(Bs.D)");
        countryName.add("VES-Venezuela(Bs.S)");
        countryName.add("VND-Vietnam(₫)");
        countryName.add("XAF-Central Africa(FCFA)");
        countryName.add("XCD-Eastern Caribbean(XCD)");
        countryName.add("XOF-West Africa(CFA)");
        countryName.add("XPF-CFP Franc(F)");
        countryName.add("YER-Yemen(YER)");
        countryName.add("ZAR-South Africa(R)");
        countryName.add("ZMW-Zambia(K)");
        // Add more countries here...

        // Prepare the country list
        List<String> countrySymbol = new ArrayList<>();
        countrySymbol.add("DH");
        countrySymbol.add("Afs");
        countrySymbol.add("Lek");
        countrySymbol.add("AMD");
        countrySymbol.add("Kz");
        countrySymbol.add("AU$");
        countrySymbol.add("Afl.");
        countrySymbol.add("AZN");
        countrySymbol.add("KM");
        countrySymbol.add("Bds$");
        countrySymbol.add("৳");
        countrySymbol.add("LV");
        countrySymbol.add("BD");
        countrySymbol.add("B$");
        countrySymbol.add(",Bs");
        countrySymbol.add("R$");
        countrySymbol.add("P");
        countrySymbol.add("Br");
        countrySymbol.add("BZ$");
        countrySymbol.add("CA$");
        countrySymbol.add("FC");
        countrySymbol.add("CHF");
        countrySymbol.add("CLP$");
        countrySymbol.add("CN¥");
        countrySymbol.add("COL$");
        countrySymbol.add("₡");
        countrySymbol.add("CUC");
        countrySymbol.add("$MN");
        countrySymbol.add("KC");
        countrySymbol.add("DK");
        countrySymbol.add("RD$");
        countrySymbol.add("دج");
        countrySymbol.add("E£");
        countrySymbol.add("Br");
        countrySymbol.add("€");
        countrySymbol.add("Fj$");
        countrySymbol.add("£");
        countrySymbol.add("₾");
        countrySymbol.add("₵");
        countrySymbol.add("Q");
        countrySymbol.add("HK$");
        countrySymbol.add("L");
        countrySymbol.add("kn");
        countrySymbol.add("Ft");
        countrySymbol.add("Rp");
        countrySymbol.add("₪");
        countrySymbol.add("₹");
        countrySymbol.add(", ع.د");
        countrySymbol.add("IRR");
        countrySymbol.add("Ikr");
        countrySymbol.add("j$");
        countrySymbol.add("JP¥");
        countrySymbol.add("jD");
        countrySymbol.add("KSh");
        countrySymbol.add("som");
        countrySymbol.add("៛");
        countrySymbol.add("₩");
        countrySymbol.add("د.ك ");
        countrySymbol.add("KYD");
        countrySymbol.add("₸");
        countrySymbol.add("₭");
        countrySymbol.add("L£ ");
        countrySymbol.add("Rs.");
        countrySymbol.add("LD");
        countrySymbol.add("MAD");
        countrySymbol.add("MDL");
        countrySymbol.add("денари");
        countrySymbol.add("K");
        countrySymbol.add("₮");
        countrySymbol.add("MOP$");
        countrySymbol.add("MUR");
        countrySymbol.add("Rf");
        countrySymbol.add("Mex$");
        countrySymbol.add("RM");
        countrySymbol.add("MT");
        countrySymbol.add("N$");
        countrySymbol.add("₦");
        countrySymbol.add("C$");
        countrySymbol.add("KR");
        countrySymbol.add("Rs");
        countrySymbol.add("NT$");
        countrySymbol.add("NZ$");
        countrySymbol.add(". ر.ع");
        countrySymbol.add("S/.");
        countrySymbol.add("PGK");
        countrySymbol.add("₱");
        countrySymbol.add("Rs");
        countrySymbol.add("zł");
        countrySymbol.add("₲");
        countrySymbol.add("QR");
        countrySymbol.add("РСД");
        countrySymbol.add("Lei");
        countrySymbol.add("руб");
        countrySymbol.add("Rwf");
        countrySymbol.add("﷼");
        countrySymbol.add("kr");
        countrySymbol.add("SD");
        countrySymbol.add("S$");
        countrySymbol.add("Sr$");
        countrySymbol.add("LS");
        countrySymbol.add("SM");
        countrySymbol.add("฿");
        countrySymbol.add("دينار ");
        countrySymbol.add("₺");
        countrySymbol.add("TT$");
        countrySymbol.add("TW$");
        countrySymbol.add("/=");
        countrySymbol.add("₴");
        countrySymbol.add("USh");
        countrySymbol.add("US$");
        countrySymbol.add("U$");
        countrySymbol.add("UZS");
        countrySymbol.add("Bs.D");
        countrySymbol.add("Bs.S");
        countrySymbol.add("₫");
        countrySymbol.add("FCFA");
        countrySymbol.add("XCD");
        countrySymbol.add("CFA");
        countrySymbol.add("F");
        countrySymbol.add("YER");
        countrySymbol.add("R");
        countrySymbol.add("K");
        // Add more countries here...

        // Set the adapter
        AdapterChooseCurrencyList adapter = new AdapterChooseCurrencyList(this, countryName, countrySymbol, Name, Symbol, next, unifiedNative, shimmer_view_container, androidId);
        rcv_currency_list.setAdapter(adapter);
    }

    public static class DeviceUtils {
        @SuppressLint("HardwareIds")
        public static String getAndroidDeviceId(Context context) {
            return Settings.Secure.getString(context.getContentResolver(), Settings.Secure.ANDROID_ID);
        }
    }
}