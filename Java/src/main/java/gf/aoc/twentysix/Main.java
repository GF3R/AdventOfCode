package gf.aoc.twentysix;

import gf.aoc.twentysix.Day7.Day7;

public class Main {
    static void main() {
        Day day;
        var input = "BSMR is at 16449,13996\n" +
                "QTGKQC is between PQCJC and MJQQDQ\n" +
                "JCW is -330,+216 from NCVDFW\n" +
                "SKJSMR is at 18048,19345\n" +
                "FQSMNR is -220,-280 from SKJSMR\n" +
                "NGGH is -310,+56 from VPRRNW\n" +
                "VD is between PMC and TFBP\n" +
                "GP is at 16765,18268\n" +
                "J is between SMNSBT and PHC\n" +
                "FJHCNW is between MSTCT and DG\n" +
                "VFRDRF is between RKTF and MGP\n" +
                "QHRSNK is between PN and RNVKF\n" +
                "JRV is between QJTR and WJQJ\n" +
                "DTNRPW is -66,-79 from QN\n" +
                "VFMBVW is between RHSG and HBND\n" +
                "DWQKWS is between JTRJRP and HTMC\n" +
                "W is +13,+165 from PFQPWF\n" +
                "CNBKM is between DCB and VV\n" +
                "DRNKWP is at 15407,14091\n" +
                "GWS is at 15214,13714\n" +
                "QMQCG is -105,+272 from BQTNSM\n" +
                "MGSVF is +90,-140 from KK\n" +
                "SWCB is between QPMTD and JBNTK\n" +
                "NR is between TR and NQMM\n" +
                "QKP is between JCC and WMN\n" +
                "JJ is -159,+20 from FKMST\n" +
                "VGHMCB is +342,+43 from JB\n" +
                "RRQF is between JMFSFD and FDBSWR\n" +
                "BMTPDN is +58,-85 from NWQG\n" +
                "JHCQW is -77,+51 from PGTCS\n" +
                "QPR is at 15863,13103\n" +
                "WHBWN is between RBVF and JR\n" +
                "BQJ is at 15082,14075\n" +
                "RSKMDQ is -85,-6 from FTGTKB\n" +
                "GRQ is +264,+40 from NCQW\n" +
                "NGMKK is between FKNWB and BKG\n" +
                "RRCSG is between FDBSWR and VBFN\n" +
                "KTBJS is -33,+268 from HST\n" +
                "SFD is -333,-11 from HG\n" +
                "MSFW is +164,-188 from KQNV\n" +
                "WVMNN is between WGT and TSPGMC\n" +
                "GCWG is between GBJJWK and NK\n" +
                "CP is between TKBJS and JBNTK\n" +
                "TQF is +173,-122 from QKFWJ\n" +
                "PR is -295,-137 from GHRCDW\n" +
                "S is between FCMCB and KP\n" +
                "RK is -233,+129 from NNPPG\n" +
                "SHPTMM is between BTJHDR and DJWN\n" +
                "QQ is -221,+104 from DBMSDP\n" +
                "VQSM is between DPPC and QWWF\n" +
                "WHQMF is between PGRJRK and DTNRPW\n" +
                "JPNGF is +2,-381 from DGMJGT\n" +
                "JGCSR is at 15407,13678\n" +
                "WQWM is +147,+66 from QFJC\n" +
                "FTT is between QFFBT and BWC\n" +
                "KNHM is +121,-184 from HSM\n" +
                "RRKFTJ is at 16579,14449\n" +
                "MFQ is -305,+244 from DHKHPB\n" +
                "GVMHCC is between DCQGP and BWC\n" +
                "FRDVMB is at 16646,14138\n" +
                "F is at 17822,18165\n" +
                "FRHMKF is between TGQS and GWS\n" +
                "KWS is -188,-135 from SFNGPW\n" +
                "KFHTCJ is -83,-107 from HTNP\n" +
                "KHTNC is +126,-218 from MNKGQW\n" +
                "NNPPG is at 16742,17843\n" +
                "BGVMT is +259,+151 from NQPRWS\n" +
                "DQGVM is +188,-89 from WJQJ\n" +
                "RWMG is between JG and PDD\n" +
                "MPDD is -16,+6 from QB\n" +
                "QFBF is between PQM and BMTPDN\n" +
                "VGHMCB is -36,-78 from BVDKK\n" +
                "GCJ is between NDBPFR and STGJ\n" +
                "MMSHS is -136,+14 from TSR\n" +
                "BHDKP is +302,-41 from JHGHNW\n" +
                "C is -94,-134 from MDHH\n" +
                "HQR is between HJF and MVJF\n" +
                "HRRGMN is at 17026,18705\n" +
                "BKGM is -156,+23 from QMBDGJ\n" +
                "MFQ is between QJPHGV and QPR\n" +
                "HGT is -91,+95 from QKT\n" +
                "CFVWWB is between WDFCNF and QFSQ\n" +
                "DGBC is -23,-166 from SPSCQ\n" +
                "QMQ is +70,-71 from SKRRBR\n" +
                "HWJTS is between KFMDSV and QQ\n" +
                "QWWF is +2,+64 from NDBPFR\n" +
                "VHVFWQ is between FFN and FQ\n" +
                "CQRVGC is at 16354,13568\n" +
                "VN is between JQMWK and KGWMPN\n" +
                "KTBJS is between JFPR and QRWKTC\n" +
                "WGPPQJ is +98,-65 from MNK\n" +
                "TSPH is between TRWKW and FTP\n" +
                "SMMKD is at 16720,13307\n" +
                "JVJV is -210,+384 from TBHJKS\n" +
                "PTPP is -156,+23 from QMBDGJ\n" +
                "SJC is between GWFHT and HDS\n" +
                "GFDJND is -29,-27 from JT\n" +
                "KNCHB is -81,+323 from HN\n" +
                "PK is between TDT and MPDD\n" +
                "KVJP is at 16317,14618\n" +
                "JQWW is at 15496,14034\n" +
                "DPM is between CRW and TCKNSJ\n" +
                "VJW is between TSPGMC and WGT\n" +
                "VCK is -90,-228 from CRWCDQ\n" +
                "RNJCG is +13,-146 from FH\n" +
                "TSVM is +117,-170 from RW\n" +
                "FP is -33,+56 from KBMFKF\n" +
                "GBJFN is at 17556,18533\n" +
                "WW is +209,+274 from QMQ\n" +
                "QQC is +144,-124 from PHNMJ\n" +
                "R is +136,+4 from NDRMW\n" +
                "WBG is between JQWW and GWKH\n" +
                "BWPWTV is -68,-2 from DWNBP\n" +
                "WNCVC is between GKQ and WSMGHH\n" +
                "RQ is between VHVFWQ and TBHJKS\n" +
                "KNBKN is +67,+60 from TNGCSC\n" +
                "BSMR is between ND and GWD\n" +
                "NQPB is between DRSR and QQC\n" +
                "JKND is between TR and FV\n" +
                "JPJ is between KNHM and S\n" +
                "HGFQ is -21,+151 from BGRQT\n" +
                "JG is between KJK and QQC\n" +
                "VQGJP is at 16137,13855\n" +
                "FQGJ is between QPBF and FRHMKF\n" +
                "KCRP is between STS and DHJWT\n" +
                "RPC is between DSHD and SH\n" +
                "RMJKP is -168,+84 from CNDM\n" +
                "HQNG is +29,+27 from CQNNKN\n" +
                "GT is at 17154,19040\n" +
                "TSPH is between MFQ and FTP\n" +
                "CKTB is between BQN and NTK\n" +
                "CPDRTK is -3,-56 from HJHDPG\n" +
                "KP is between HW and D\n" +
                "DH is +256,-41 from PN\n" +
                "WDFCNF is -199,-226 from SDJQV\n" +
                "QMTT is +119,-97 from BB\n" +
                "SCC is between SPSCQ and QMDRQG\n" +
                "DGRM is +10,-83 from DRQCBJ\n" +
                "VGPC is +210,-281 from QN\n" +
                "CGKK is -252,+100 from RJNN\n" +
                "SNSSMT is +67,+35 from NCSG\n" +
                "GTNVDJ is at 15127,13973\n" +
                "PFP is +260,+221 from QF\n" +
                "QDJ is between MDQMQS and WV\n" +
                "QP is between MGSVF and NFMQHH\n" +
                "RJP is +229,-127 from JQQTDJ\n" +
                "PJQHNV is -143,-163 from RPC\n" +
                "RC is between KGHD and NTG\n" +
                "VGHMCB is +145,-75 from QNST\n" +
                "BKGH is between JTMFVP and DGWN\n" +
                "JNFCK is +85,+94 from VBV\n" +
                "WKS is at 15740,13193\n" +
                "PMPQC is -126,-30 from RJNN\n" +
                "CNDM is between MPSCSS and HJHDPG\n" +
                "KH is between NQHD and MGP\n" +
                "STGJ is -2,-64 from DPPC\n" +
                "CGKK is -252,+100 from QTKB\n" +
                "WCJJ is between PV and QPNWB\n" +
                "FRH is +44,+169 from KNJCVC\n" +
                "KSRS is between QF and CWNT\n" +
                "RRCSG is -101,+136 from CR\n" +
                "CV is at 15271,14224\n" +
                "TGVTH is +206,+199 from RWT\n" +
                "RJNN is between TNKJBH and N\n" +
                "VDKMSD is -255,+121 from VPWM\n" +
                "BQTNSM is at 16409,13291\n" +
                "JPFDVH is -250,+112 from SWFHCH\n" +
                "BBBBT is -64,+107 from DFPQHK\n" +
                "KH is at 15972,14809\n" +
                "DTKVFT is between DSGNW and BDM\n" +
                "QDJ is -84,+151 from BNTHBS\n" +
                "VD is between PMC and FHPCKD\n" +
                "SVGNVG is between FKJTGN and HKPCVC\n" +
                "KRNMH is between B and FDG\n" +
                "WP is +82,-51 from RNVKF\n" +
                "MNHW is between CGTGHG and NVHPHB\n" +
                "DTM is between PNQCT and PFPKVM\n" +
                "PDS is between BHGV and JBT\n" +
                "PP is +162,-22 from BKGM\n" +
                "FPWFV is at 17312,18688\n" +
                "PKHHMQ is between HTMC and JTRJRP\n" +
                "FPGHQ is between GFQP and DRJPQ\n" +
                "GDSFSD is -70,-199 from PRRFB\n" +
                "FRH is +44,+169 from FJHCNW\n" +
                "CWCRN is +61,-87 from DRSR\n" +
                "MR is at 16315,13711\n" +
                "WBG is at 15215,13996\n" +
                "NVHPHB is +62,-269 from WJ\n" +
                "SSV is -32,-215 from DWQKWS\n" +
                "PFKK is at 17478,18062\n" +
                "NWQG is between WCP and QKJRT\n" +
                "PTKH is +202,+179 from RHT\n" +
                "CH is at 17965,18183\n" +
                "RTQ is -46,-162 from PNM\n" +
                "TPHMD is between NS and FWFDN\n" +
                "KNJCVC is between SJ and DWMC\n" +
                "CMRQ is between GD and PD\n" +
                "RRQF is between JMFSFD and WFRF\n" +
                "VBFN is between KHQJN and VVSFHN\n" +
                "PRVTB is +57,+214 from SNMBM\n" +
                "KTBF is between BRJCRV and PTKH\n" +
                "JDTC is -333,+255 from VSTVH\n" +
                "FTCMCN is at 14990,14696\n" +
                "PN is between HGHC and BWBM\n" +
                "DGF is -220,+102 from KNDGWH\n" +
                "QMP is at 15580,13296\n" +
                "TSBCR is -181,+226 from JDCDVR\n" +
                "SPSCQ is +18,-302 from WV\n" +
                "RWMG is +4,+12 from KSNGHG\n" +
                "JMDW is +315,-315 from PDD\n" +
                "VJT is between QNWNCV and KQBSSF\n" +
                "GNF is +369,-205 from BVW\n" +
                "WHMMB is between MHR and WJQJ\n" +
                "FK is -240,+99 from TP\n" +
                "JNF is between H and PVJ\n" +
                "DPM is between CRW and QFFBT\n" +
                "BQJ is between BCG and RQHWDJ\n" +
                "NTBT is between FJTK and TG\n" +
                "PG is +18,-198 from X\n" +
                "VKVSW is between KVJP and FBTGK\n" +
                "RFT is +205,-38 from FGH\n" +
                "CWR is between TKBJS and JBNTK\n" +
                "T is -103,+103 from VRTKG\n" +
                "PVJKB is between FSKM and HHGQ\n" +
                "DF is between MNVPQ and PKDPWF\n" +
                "WHQMF is between PGRJRK and GBJJWK\n" +
                "WMCSQ is -75,+51 from PSRBTD\n" +
                "QKFWJ is at 15915,14678\n" +
                "MKTG is -297,-110 from SH\n" +
                "RFT is between TNGCSC and MK\n" +
                "SRJJJN is between KBPS and MFNVMN\n" +
                "PSRBTD is at 15744,13897\n" +
                "CSBGQD is +237,+90 from VVQFTT\n" +
                "TGVTH is +391,-175 from NDTRH\n" +
                "SP is between NTK and BQN\n" +
                "PTPP is at 16093,14542\n" +
                "DSHD is +2,-381 from DGMJGT\n" +
                "MR is -1,-171 from TDR\n" +
                "NRWC is between WWH and JKND\n" +
                "KBHQ is at 17040,18832\n" +
                "CSDCFQ is at 15768,12758\n" +
                "DCD is at 18309,17849\n" +
                "NB is between VNPFB and KNW\n" +
                "RPCTFG is +347,-90 from SRMB\n" +
                "QRQBHM is -332,-115 from RTPF\n" +
                "KQNV is +120,-155 from HBVHGP\n" +
                "QGBHM is +42,+117 from GTV\n" +
                "FT is between BBBBT and SHFVW\n" +
                "QPBF is between BCG and RQHWDJ\n" +
                "VN is between MVJF and KGWMPN\n" +
                "PGBF is between GN and HJSP\n" +
                "FTQBFD is +65,+27 from HGKSMC\n" +
                "SVV is -37,+73 from HJ\n" +
                "MMM is between SDQ and P\n" +
                "SVGNVG is -5,+303 from PTRV\n" +
                "QKC is between DMHBHS and QSSDF\n" +
                "HSD is -221,-17 from SBRBPS\n" +
                "K is -99,+122 from CC\n" +
                "KBT is -296,-152 from KW\n" +
                "GRQV is +173,+2 from KSRS\n" +
                "CGHVTN is between RJN and NGWMM\n" +
                "VPWM is at 17942,18479\n" +
                "JGCSR is between GQT and BPM\n" +
                "GDS is between GCJ and MJQQDQ\n" +
                "WNCVC is between TDH and PBGH\n" +
                "MF is +41,-13 from QKQFVP\n" +
                "PBPQ is between MSMGC and TP\n" +
                "HKPB is between VMDCD and QD\n" +
                "WHF is between QGJGP and BFJPHN\n" +
                "WJVCN is -270,-18 from TGQS\n" +
                "CSQGB is between WD and GKQ\n" +
                "GKH is between CGC and WSMGHH\n" +
                "VJRWVG is +146,-151 from DHTW\n" +
                "SNCGV is between PD and GD\n" +
                "GVVKBC is between JJV and WBG\n" +
                "WD is between TM and KWMFRK\n" +
                "VFMBVW is +32,+171 from GNSQCM\n" +
                "NHBH is at 15482,14045\n" +
                "JNT is +64,-262 from G\n" +
                "TSR is at 15630,14516\n" +
                "PR is -295,-137 from SGHQPN\n" +
                "NS is +171,+187 from QBQ\n" +
                "KMN is +204,+82 from BRNPBT\n" +
                "NV is between DRNKWP and RKHF\n" +
                "SWCB is -221,+104 from DBMSDP\n" +
                "QPBF is -59,+293 from WK\n" +
                "PV is at 16905,17734\n" +
                "SWBW is between FBBPKR and PGTCS\n" +
                "FVNG is -188,+62 from SHPTMM\n" +
                "MKTG is -297,-110 from NNVJW\n" +
                "SJC is -50,-147 from DHWTR\n" +
                "FBBPKR is +77,-51 from WHDP\n" +
                "PDQNF is -264,-219 from TQPKH\n" +
                "GDG is at 17431,19185\n" +
                "JDCDVR is between TVGR and VBHNW\n" +
                "WW is between TK and GMQC\n" +
                "GWFHT is -322,+231 from TTKNGH\n" +
                "BVN is between DF and FMD\n" +
                "WP is +82,-51 from KM\n" +
                "DHJWT is -97,-104 from KBPS\n" +
                "VKPS is -398,-141 from NCQW\n" +
                "BSRV is at 15991,14896\n" +
                "JK is -1,-171 from TDR\n" +
                "PRVTB is -36,-78 from BVDKK\n" +
                "TVGR is between GJBVR and RVSV\n" +
                "VBV is at 15740,13836\n" +
                "WH is +143,+18 from QRWKTC\n" +
                "JWNWJ is between GWVT and NFS\n" +
                "FKNWB is -127,-255 from MJMR\n" +
                "RNJCG is -36,-72 from DK\n" +
                "GJ is between BGRQT and MVGQGW\n" +
                "GFQP is +242,+195 from MKGNR\n" +
                "ND is +279,+63 from JSW\n" +
                "GG is -114,+61 from CNQVVF\n" +
                "NHBH is +205,-38 from FGH\n" +
                "BN is between SWBW and QP\n" +
                "SWFHCH is +202,+179 from RHT\n" +
                "QRQBHM is -332,-115 from QDJ\n" +
                "GJKDW is at 16136,13940\n" +
                "PKHHMQ is +80,-29 from MSJF\n" +
                "PKDPWF is +35,+287 from WDC\n" +
                "WFSJSV is -68,-2 from DWNBP\n" +
                "CFVWWB is between QFSQ and HKPCVC\n" +
                "TSPH is -118,-140 from DNW\n" +
                "NS is between HQS and QSVRWV\n" +
                "FFPCJ is at 14853,13425\n" +
                "GDFTC is -56,-50 from QPR\n" +
                "JQMWK is +338,+14 from WQQBGJ\n" +
                "FTCMCN is between QKQFVP and CCBCH\n" +
                "GRQ is +264,+40 from TR\n" +
                "HBWVKT is +161,+100 from PFKK\n" +
                "GNSQCM is between KBT and KRVHG\n" +
                "NN is between VPPJK and MSBBF\n" +
                "NBM is +80,-29 from MSJF\n" +
                "BMTPDN is +58,-85 from RKHF\n" +
                "VTTW is at 17902,18085\n" +
                "MHPRJC is at 17283,17882\n" +
                "DDQWT is -33,+56 from KBMFKF\n" +
                "HQ is between GG and DGVGPC\n" +
                "FT is between SHFVW and RJQ\n" +
                "PKTHHG is at 15718,13862\n" +
                "GCK is at 17027,19016\n" +
                "DTNRPW is between WMN and QHJND\n" +
                "VRGCBF is -101,+136 from CR\n" +
                "QGBHM is +6,-291 from SFD\n" +
                "JRW is -371,+84 from JC\n" +
                "TQF is +173,-122 from JVJD\n" +
                "BFJPHN is at 17311,17644\n" +
                "QV is +31,+146 from BHDKP\n" +
                "JMST is +3,+187 from NQMM\n" +
                "BVW is -333,-11 from HG\n" +
                "WMCSQ is -75,+51 from FFTPTK\n" +
                "TFBP is between TCG and SRJJJN\n" +
                "QFJC is between KDGH and GTJMR\n" +
                "GKH is between CGC and PGV\n" +
                "CNP is between PQM and PGJ\n" +
                "RW is +140,+189 from MFFMH\n" +
                "TSBCR is -181,+226 from DBDCF\n" +
                "NTBT is between CMW and TG\n" +
                "JG is -315,+315 from VTCGH\n" +
                "NN is between GKRRFK and MSBBF\n" +
                "DMD is -130,-149 from FBWMC\n" +
                "MWP is between DDVMBK and TT\n" +
                "RSKMDQ is at 16008,13125\n" +
                "GCWG is between RFRCVJ and NK\n" +
                "QGMT is between MCCC and GDS\n" +
                "DRJPQ is between WQH and DPCNT\n" +
                "NTG is between RTNW and SMJQHQ\n" +
                "KNCHB is at 16116,13453\n" +
                "QPNWB is +13,-96 from HSD\n" +
                "KQBSSF is +56,+29 from FQ\n" +
                "KFFJJC is between GDG and TDW\n" +
                "JK is between JKFJ and MJMR\n" +
                "JQQTDJ is at 16391,13350\n" +
                "SCM is at 16070,13339\n" +
                "KCRP is between NCHG and FK\n" +
                "DNJ is at 15616,13835\n" +
                "SVV is -37,+73 from SGHQPN\n" +
                "FW is -69,+125 from VNC\n" +
                "JCW is -330,+216 from RC\n" +
                "WQH is between GQT and BPM\n" +
                "PJN is between SNSSMT and VFMM\n" +
                "TCG is between GHBGJK and HJ\n" +
                "BTSQM is at 17758,18505\n" +
                "MW is between BVVBGH and HTCTQK\n" +
                "WMB is between MNQHGS and FGP\n" +
                "QHRSNK is between NCSG and NNPVG\n" +
                "PFQPWF is at 16987,18797\n" +
                "QFJFC is between DNGC and SBFBRT\n" +
                "FWTFHJ is +219,+118 from RQJ\n" +
                "WKRFQQ is at 15559,14513\n" +
                "NGGH is +235,+71 from FFTPTK\n" +
                "QNFBG is +146,-151 from DHTW\n" +
                "DSHB is +391,-175 from NDTRH\n" +
                "SPV is between TSR and BQBJ\n" +
                "SP is between BRR and VS\n" +
                "HVWWCK is between SNCGV and HTVJGP\n" +
                "KBJ is at 16630,18758\n" +
                "MPSCSS is +6,+89 from VFMV\n" +
                "MJCR is +53,+274 from TDR\n" +
                "SBRBPS is at 16847,18113\n" +
                "BGM is -242,-195 from DRJPQ\n" +
                "FFPCJ is +52,-325 from HJF\n" +
                "KNBKN is +67,+60 from DDVMBK\n" +
                "CG is +184,+87 from FVNG\n" +
                "PP is +162,-22 from WMB\n" +
                "HTCTQK is between CWR and JMST\n" +
                "NQCPNR is +101,+379 from NNFDQT\n" +
                "WRTQHS is +372,-85 from SS\n" +
                "KMKMN is -60,-43 from GMQNJJ\n" +
                "DR is between NPHMDH and CNBKM\n" +
                "JSWP is +171,-110 from CTW\n" +
                "KPS is +96,+22 from SCR\n" +
                "QV is at 16287,14036\n" +
                "RKP is at 16571,17876\n" +
                "CQRVGC is between TDH and PBGH\n" +
                "TNS is +91,-95 from MMQW\n" +
                "DFST is between TM and KWMFRK\n" +
                "QTGKQC is between KKNWNT and PQCJC\n" +
                "DCQGP is between SKK and WDC\n" +
                "HWJTS is between KFMDSV and JWNWJ\n" +
                "HFSC is at 17727,18171\n" +
                "HDRPNG is between GDSFSD and RBVF\n" +
                "WKS is between BGWPN and WFRF\n" +
                "VNC is between TTH and QFCSC\n" +
                "WJVCN is -270,-18 from BQTMTG\n" +
                "GDNFHG is between KGW and WHN\n" +
                "FWTFHJ is +219,+118 from HFTMHH\n" +
                "HR is at 17330,18831\n" +
                "NQQBS is +264,+219 from THWPNJ\n" +
                "GSK is +242,-69 from WHF\n" +
                "PSSDSM is between CSDCFQ and NGWMM\n" +
                "NNVJW is between SMG and CFTMHQ\n" +
                "WJQS is +11,+32 from QFCSC\n" +
                "MNQHGS is -73,-54 from BSRV\n" +
                "JGTPFD is -96,-85 from FHVKGM\n" +
                "QJTR is -78,+149 from JSRR\n" +
                "GNF is +369,-205 from JR\n" +
                "PJ is between MF and WSPT\n" +
                "MFNVMN is +97,+104 from STS\n" +
                "PPDS is between CQQN and QNSD\n" +
                "NFS is at 16396,13744\n" +
                "VVSFHN is between QKT and TNS\n" +
                "PCSHFS is between KJJPWK and VJRWVG\n" +
                "SMJQHQ is between RSVC and QWWJ\n" +
                "DTKVFT is -98,-456 from FWF\n" +
                "BHRNRH is +176,+102 from GNRG\n" +
                "DFPQHK is +18,-127 from MKVFSK\n" +
                "FSM is between VTBVT and KBJQRP\n" +
                "WWH is between SMG and CFTMHQ\n" +
                "HMSN is between NV and FW\n" +
                "FKKH is +176,+231 from GP\n" +
                "BN is +96,+22 from SCR\n" +
                "KSRS is between WHDP and JHCQW\n" +
                "VJJR is +22,+1 from HR\n" +
                "CKVNBW is +343,+245 from Q\n" +
                "GTG is -323,+12 from MKBM\n" +
                "FPHD is -66,-86 from BVW\n" +
                "TWVWVM is +205,-72 from DKBGQH\n" +
                "NP is -210,-128 from KFQMW\n" +
                "PHN is +13,-146 from FH\n" +
                "B is +219,+126 from WTKHHR\n" +
                "GBKFN is -90,+140 from NFMQHH\n" +
                "PTKH is between FJ and FBTGK\n" +
                "DP is between HV and WF\n" +
                "QBSQDH is between WQQBGJ and NGGH\n" +
                "KFMDSV is +142,-73 from GCKP\n" +
                "WFF is between RJP and VGPC\n" +
                "DFST is +41,+105 from RPCTFG\n" +
                "TT is +57,+214 from SNMBM\n" +
                "WNBJ is between JNF and VMJND\n" +
                "NQHD is at 15939,15132\n" +
                "RTQ is between PFPKVM and PNQCT\n" +
                "DRVC is +128,+263 from WFF\n" +
                "RVSV is -311,-234 from DBFJ\n" +
                "CCRCN is -343,-245 from M\n" +
                "GN is at 17217,18172\n" +
                "JRG is +36,+364 from V\n" +
                "PMPQC is -126,-30 from PVQFJN\n" +
                "WTKHHR is at 16794,18165\n" +
                "CV is between VSMJG and KJ\n" +
                "DPT is at 16268,13514\n" +
                "DFR is -16,-245 from HBWVKT\n" +
                "NNFDQT is between JRV and VHQWFV\n" +
                "FHVKGM is -77,+157 from KGHD\n" +
                "PHN is between JT and HQNG\n" +
                "VFRDRF is +48,-163 from PJWQ\n" +
                "NDRMW is between DMD and T\n" +
                "MSTCT is -309,+117 from TVGR\n" +
                "DGNJT is at 16144,13900\n" +
                "BVVBGH is -183,+227 from SPNP\n" +
                "MNNFGH is at 15277,14173\n" +
                "KJ is between MNNFGH and GTNVDJ\n" +
                "QMP is between DSGNW and BDM\n" +
                "SKRRBR is -323,+12 from MKBM\n" +
                "GPCB is -14,-146 from GTFCB\n" +
                "QFCSC is between CPR and RNVKF\n" +
                "VJT is at 16396,13105\n" +
                "NPHMDH is between DCD and QDGP\n" +
                "FG is at 18103,18406\n" +
                "MSG is -311,-234 from DBFJ\n" +
                "DDQWT is -203,-140 from TBHJKS\n" +
                "WKRFQQ is between WHMMB and CPDRTK\n" +
                "FDJMTH is at 17680,18229\n" +
                "HHHCV is between RGSFD and MDQRCJ\n" +
                "RSNMJ is between VJW and PWMWDQ\n" +
                "FDQCJ is +168,-202 from CG\n" +
                "JSWP is +98,-65 from MNK\n" +
                "PQM is between BRNPBT and QK\n" +
                "VBHNW is +309,-117 from DG\n" +
                "V is at 17084,18624\n" +
                "QGMT is between MCCC and SP\n" +
                "HJKB is -33,+268 from HST\n" +
                "SMJQHQ is between QWWJ and KHQJN\n" +
                "SNSMPS is +17,+214 from RGSFD\n" +
                "PJN is between GVVKBC and QDCW\n" +
                "RHSG is between NP and BWBM\n" +
                "DBKK is between HQ and GBK\n" +
                "VRTKG is between K and MMM\n" +
                "FJHCNW is between QNWNCV and RRD\n" +
                "BWQH is between ST and BQJ\n" +
                "CRCRVC is at 16852,18355\n" +
                "CDM is between MBWKDB and QSVRWV\n" +
                "HBCFM is -107,+249 from GR\n" +
                "BRFMS is at 15015,13816\n" +
                "CCBCH is -41,+13 from WSPT\n" +
                "DNJ is between MMQW and HGT\n" +
                "JFPR is -143,-18 from RGN\n" +
                "SJ is -157,+209 from SPNP\n" +
                "BQBJ is between QSB and BM\n" +
                "GJKDW is +95,+86 from SFNGPW\n" +
                "QTKB is between SCC and NQPB\n" +
                "TCKNSJ is +135,-53 from PCSM\n" +
                "CSDCFQ is +121,-5 from WWK\n" +
                "CHMBWG is between NQPRWS and KWCPQS\n" +
                "JTKV is +296,+152 from KRVHG\n" +
                "SDQ is between FDQCJ and FHCRMF\n" +
                "BJN is between Q and CCRCN\n" +
                "NFSF is at 16465,13221\n" +
                "SC is at 15524,13689\n" +
                "GQB is +165,-49 from KKNWNT\n" +
                "HCWK is at 17964,18180\n" +
                "FKHJH is -14,-130 from WNGKNS\n" +
                "GWKH is -305,+244 from DHKHPB\n" +
                "QGJGP is between MHPRJC and FNQTD\n" +
                "PGV is at 16225,13781\n" +
                "MSMGC is +240,-99 from NCHG\n" +
                "HHGQ is +140,+189 from MFFMH\n" +
                "SMNSBT is +151,+126 from KHTNC\n" +
                "PFPKVM is between JWHFFT and BGM\n" +
                "KBSKT is -333,+255 from VSTVH\n" +
                "FCMCB is -311,-242 from GPCB\n" +
                "PHC is -106,-100 from NDN\n" +
                "QJTR is -188,+89 from SVTB\n" +
                "HH is -125,-268 from QNSD\n" +
                "WV is -44,-177 from KCH\n" +
                "CSBGQD is between TK and GMQC\n" +
                "KKQ is at 16085,14016\n" +
                "JC is between WQTK and DD\n" +
                "RVSV is between GKRRFK and QQPVPQ\n" +
                "HDGTPK is +338,+14 from WQQBGJ\n" +
                "GTV is at 16567,12919\n" +
                "BTJHDR is -387,+78 from GC\n" +
                "PJQHNV is -143,-163 from NB\n" +
                "TC is +154,-396 from FPWFV\n" +
                "DGWN is between VDKMSD and RVRGC\n" +
                "CRWCDQ is between VH and BTSQM\n" +
                "PBQFMP is +100,-257 from HCH\n" +
                "SNSMPS is +17,+214 from FQGJ\n" +
                "VMJND is -141,+40 from QJVGG\n" +
                "PT is between HGFQ and QKC\n" +
                "KPS is between BQTNSM and VHPS\n" +
                "RSVC is between TRWKW and RQJ\n" +
                "BVDP is -202,+76 from KWG\n" +
                "GFMB is at 17900,17863\n" +
                "SCM is between FTGTKB and MW\n" +
                "PKTHHG is between WF and HV\n" +
                "CMW is between KBH and PGV\n" +
                "VTBVT is -122,+141 from KFFJJC\n" +
                "GVGTT is between NBM and DPMD\n" +
                "NGMKK is +347,-90 from SRMB\n" +
                "SWCB is between CMW and GBNKR\n" +
                "QNH is between QSB and BM\n" +
                "RMJKP is -168,+84 from PT\n" +
                "HSM is between FSM and KBHQ\n" +
                "DBMHN is at 16995,19566\n" +
                "HDGTPK is -160,-136 from NCVDFW\n" +
                "CHMBWG is between DGRM and KWCPQS\n" +
                "VPPJK is at 15975,13694\n" +
                "GJ is between SDJQV and MVGQGW\n" +
                "DKBGQH is between KBJ and W\n" +
                "HQR is between DNGC and SBFBRT\n" +
                "GVGTT is between NQQBS and TQPKH\n" +
                "WGN is between N and NWGPRC\n" +
                "PVJ is -137,+58 from VCK\n" +
                "KNDGWH is at 17965,18328\n" +
                "D is +63,-288 from GCK\n" +
                "HJKB is between SVTB and DQGVM\n" +
                "PG is +18,-198 from HDRPNG\n" +
                "WFSJSV is +6,+89 from VFMV\n" +
                "PJWQ is +206,+199 from RWT\n" +
                "SGTHRB is between WH and RGN\n" +
                "PDS is between JBT and MNS\n" +
                "HJSP is at 17229,18144\n" +
                "DJWN is at 17041,17985\n" +
                "DPMD is -50,-147 from DHWTR\n" +
                "VP is +61,+13 from HMSN\n" +
                "FDG is +187,-153 from BKGH\n" +
                "WTJVNH is between PFP and SS\n" +
                "NFSF is +38,-78 from WTJVNH\n" +
                "SSV is +4,+12 from KSNGHG\n" +
                "QGQFJJ is between SCJ and BGPNW\n" +
                "QNFBG is at 15472,13778\n" +
                "RJQ is -134,-136 from BCWHD\n" +
                "SG is at 17907,18451\n" +
                "SC is between VTCGH and JMDW\n" +
                "GC is at 17670,17875\n" +
                "MDQMQS is -18,+302 from QMDRQG\n" +
                "VMDCD is +144,-124 from PHNMJ\n" +
                "MSFW is between FHPCKD and RJN\n" +
                "RTPF is between VKVSW and RRKFTJ\n" +
                "WQWM is between MKGNR and BGM\n" +
                "HGKSMC is at 16919,19153\n" +
                "DCB is between CH and QFQ\n" +
                "QJVGG is between FDJMTH and GBJFN\n" +
                "WHN is +14,-135 from VNW\n" +
                "HDBGKS is at 16822,13252\n" +
                "DWMC is between GBKFN and KK\n" +
                "DKFR is at 15557,13882\n" +
                "QGQFJJ is between HQS and SCJ\n" +
                "DRVC is +128,+263 from BHGV\n" +
                "DKFR is -159,+20 from FKMST\n" +
                "P is between BHRNRH and TPWW\n" +
                "PTRV is +14,-135 from VNW\n" +
                "KTBF is between BRJCRV and BVJVM\n" +
                "BJN is -175,+39 from MP\n" +
                "JKHJDN is between VSMJG and WHMMB\n" +
                "PK is between VQGJP and TDT\n" +
                "KWG is at 18195,18165\n" +
                "PPDS is between WCP and QNSD\n" +
                "JNFCK is +85,+94 from DDVMBK\n" +
                "VQSM is +165,+8 from WGPPQJ\n" +
                "TSVM is between CQNNKN and GFDJND\n" +
                "NGM is -279,-63 from GWD\n" +
                "CDM is between MBWKDB and DP\n" +
                "HBCFM is -107,+249 from MK\n" +
                "BGVMT is at 15741,14312\n" +
                "TDW is +81,-211 from JRG\n" +
                "PBW is -186,-140 from GBV\n" +
                "QKHSMR is between KNW and VNPFB\n" +
                "HBVHGP is between N and NWGPRC\n" +
                "JR is between MNS and VHQWFV\n" +
                "QKHSMR is at 15934,14009\n" +
                "VV is at 17840,18011\n" +
                "NDN is -132,+69 from DFR\n" +
                "HW is at 17122,18758\n" +
                "PBVT is between BRFMS and JJ\n" +
                "QB is +130,-19 from WNGKNS\n" +
                "KBJQRP is between TWVWVM and VJJR\n" +
                "FBWSW is +192,-180 from JRW\n" +
                "NQCPNR is +101,+379 from CSQGB\n" +
                "DMHBHS is between TN and PJQHNV\n" +
                "BJN is between BGN and PRRFB\n" +
                "FJTK is at 16339,13528\n" +
                "FNQTD is -23,-199 from HRRGMN\n" +
                "NRWC is between CWCRN and ST\n" +
                "CP is at 16047,13507\n" +
                "RSNMJ is between PWMWDQ and VS\n" +
                "CNP is between DBDCF and PGJ\n" +
                "HVWWCK is between HTVJGP and BFPKJN\n" +
                "H is -235,-162 from FG\n" +
                "TTKNGH is between WJ and GKRTFQ\n" +
                "BGPNW is -98,-456 from FWF\n" +
                "QKJRT is -134,-136 from BCWHD\n" +
                "KBSKT is -310,+56 from VPRRNW\n" +
                "GBK is between WNBJ and DPGC\n" +
                "G is +237,-75 from PBQFMP\n" +
                "NTG is -315,-38 from CRHND\n" +
                "JTMFVP is +110,-24 from FNTD\n" +
                "CWNT is -260,-221 from SS\n" +
                "PNM is +174,-121 from PJ\n" +
                "FFN is -56,-29 from QNWNCV\n" +
                "QDGP is at 18199,17807\n" +
                "CRHND is +2,-250 from CTW\n" +
                "FBTGK is at 16697,14160\n" +
                "PCSHFS is between DKG and SRW\n" +
                "FV is -7,+64 from NSGN\n" +
                "JJMN is -20,+114 from DDKT\n" +
                "DWJTJC is -36,-72 from DK\n" +
                "JJMN is between KFQMW and PPT\n" +
                "PCSM is between VKPS and VRGCBF\n" +
                "MW is +206,+139 from BTCMMS\n" +
                "RQ is between BRNPBT and QK\n" +
                "GVMHCC is between DRQCBJ and GR\n" +
                "CC is between DBKK and GSK\n" +
                "VDRFK is +99,+8 from CRCRVC\n" +
                "VVQFTT is between QDCW and GVVKBC\n" +
                "HCH is -138,+33 from DBMHN\n" +
                "QFQ is at 17603,17739\n" +
                "WVMNN is -81,+323 from HN\n" +
                "GTFCB is between FQSMNR and JNT\n" +
                "VP is at 15549,13890\n" +
                "FBWMC is between VDRFK and FKKH\n" +
                "GKRTFQ is -62,+269 from CGTGHG\n" +
                "KJJPWK is at 15796,14318\n" +
                "FWFDN is between KDGH and GTJMR\n" +
                "TPWW is between WCJJ and KRNMH\n" +
                "JHDT is at 15998,14329\n" +
                "PPT is +210,+128 from BWBM\n" +
                "JKHJDN is at 15327,14386\n" +
                "KMKMN is between DPT and FPGHQ\n" +
                "WCPGHC is between SSM and KFHTCJ\n" +
                "QH is between WH and KNCHB\n" +
                "KTTVP is between FGP and BVJVM\n" +
                "JHDT is -126,-78 from JPFDVH\n" +
                "HHHCV is between HDS and MDQRCJ\n" +
                "GNRG is between RKP and RK\n" +
                "GQB is +165,-49 from NSGN\n" +
                "DGVGPC is between SG and DR\n" +
                "BFPKJN is between WQTK and DD\n" +
                "BWPWTV is -131,+51 from HBND\n" +
                "GWVT is at 15922,13808\n" +
                "HDBGKS is between SMMKD and RFRCVJ\n" +
                "JGTPFD is -96,-85 from QNST\n" +
                "DGNJT is -174,+258 from GMQNJJ\n" +
                "GDFTC is -56,-50 from VHPS\n" +
                "FNTD is between FTQBFD and GT\n" +
                "MNKGQW is at 17206,18230\n" +
                "GBNKR is between MKVFSK and JDTC\n" +
                "WGN is +93,+116 from QJNJ\n" +
                "QFJFC is between THWPNJ and PDQNF\n" +
                "BNGSW is at 16700,14170\n" +
                "BGWPN is +121,-5 from WWK\n" +
                "BGN is +70,+199 from RBVF\n" +
                "FGP is between JPNGF and BVJVM\n" +
                "DH is between CQQN and QKP\n" +
                "WQH is between SRKGQP and WJQS\n" +
                "GHBGJK is between KGP and VDVS\n" +
                "DWJTJC is between JCC and WMN\n" +
                "WCPGHC is between SSM and TPHMD\n" +
                "FTT is between DKG and SRW\n" +
                "MDHH is between PGBF and DGF\n" +
                "PVQFJN is between JSW and NGM\n" +
                "CKTB is between WGN and QMTT\n" +
                "JVJD is between QSSDF and DMHBHS\n" +
                "FRDVMB is -186,-140 from GBV\n" +
                "GDNFHG is between KGW and GHRCDW\n" +
                "RVRGC is between HCWK and TC\n" +
                "SHOVEL is between R and JPJ\n" +
                "FHCRMF is between J and C\n" +
                "QNH is +84,+243 from TT\n" +
                "MNHW is at 15279,13559\n" +
                "FBWSW is between CKVNBW and M\n" +
                "NTH is between BQN and TCG\n" +
                "KKQ is -213,+192 from NQMM\n" +
                "FKHJH is -14,-130 from ST\n" +
                "DPGC is -10,+83 from JTWSWJ\n" +
                "BQTMTG is at 14666,13716\n" +
                "JTWSWJ is between HFSC and BVDP\n" +
                "QQPVPQ is -170,-327 from KWS\n" +
                "BVN is between DTM and FMD\n" +
                "VH is -18,+242 from F\n" +
                "HFTMHH is between JHGHNW and PBVT\n" +
                "NW is at 18074,18189\n" +
                "SGTHRB is +319,+239 from PBPQ\n" +
                "CNQVVF is between MRG and GFMB\n" +
                "TTH is -11,-32 from SRKGQP\n" +
                "HKPB is between VS and QD\n" +
                "MRG is between VTTW and NW\n" +
                "JKFJ is +127,+255 from BKG\n" +
                "PBW is between KW and JTKV\n" +
                "PVJKB is between FSKM and MSG\n" +
                "FP is between KGP and VDVS\n" +
                "CGHVTN is between NGWMM and KM\n" +
                "RKTF is at 15431,14202\n" +
                "SPV is at 15528,14647\n" +
                "FTW is between JTKV and BGRQT\n" +
                "NNPVG is -67,-35 from VFMM\n" +
                "SKK is -35,-287 from MNVPQ\n" +
                "CMRQ is +164,-193 from BB\n" +
                "BNGSW is -20,+114 from DDKT\n" +
                "GTG is -83,-107 from HTNP\n" +
                "DSHB is +67,-22 from FKJTGN";

        day = new Day7();

        var result = day.processPart1(input);
        System.out.println("Part 1 "+result);

        var result2 = day.processPart2(input);
        System.out.println("Part 2 "+result2);
    }
}
