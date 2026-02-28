package com.test.port;


/**
 * <p> </p>
 * <p>Copyright: Copyright (C) 2022 XXX, Inc. All rights reserved. </p>
 * <p>Company: 上海赢他网络科技有限公司</p>
 *
 * @author: Chuved
 * @since: 2024/4/22
 */
public class YTPortMysqlResp {
    /*
    * 港口名称
    */
    private String portName;
    /*
     * 港口英文名
     */
    private String portNameEn;
    /*
     * 港口类型： 1 海运港 2 内陆点 3 铁路堆场 4 空运港
     */
    private String tmsPortTypeDesc;
    /*
     * 港口code
     */
    private String portCode;
    /*
     * 类型： 1670 起运港 1671 目的港
     */
    private String portTypeDesc;
    /*
     * 港口状态： 0 停用 1 启用
     */
    private String statusDesc;
    /*
     * 创建时间
     */
    private String createTime;

    public String getPortName() {
        return portName;
    }

    public String getPortNameEn() {
        return portNameEn;
    }

    public String getTmsPortTypeDesc() {
        return tmsPortTypeDesc;
    }

    public String getPortCode() {
        return portCode;
    }

    public String getPortTypeDesc() {
        return portTypeDesc;
    }

    public String getStatusDesc() {
        return statusDesc;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setPortName(String portName) {
        this.portName = portName;
    }

    public void setPortNameEn(String portNameEn) {
        this.portNameEn = portNameEn;
    }

    public void setTmsPortTypeDesc(String tmsPortTypeDesc) {
        this.tmsPortTypeDesc = tmsPortTypeDesc;
    }

    public void setPortCode(String portCode) {
        this.portCode = portCode;
    }

    public void setPortTypeDesc(String portTypeDesc) {
        this.portTypeDesc = portTypeDesc;
    }

    public void setStatusDesc(String statusDesc) {
        this.statusDesc = statusDesc;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }
}
