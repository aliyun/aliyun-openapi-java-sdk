/*
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.aliyuncs.domain.model.v20180208;

import java.util.List;
import com.aliyuncs.AcsResponse;
import com.aliyuncs.domain.transform.v20180208.QueryExportDomainExpireSnatchsResponseUnmarshaller;
import com.aliyuncs.transform.UnmarshallerContext;

/**
 * @author auto create
 * @version 
 */
public class QueryExportDomainExpireSnatchsResponse extends AcsResponse {

	private String requestId;

	private List<PartnerAuctionVo> data;

	public String getRequestId() {
		return this.requestId;
	}

	public void setRequestId(String requestId) {
		this.requestId = requestId;
	}

	public List<PartnerAuctionVo> getData() {
		return this.data;
	}

	public void setData(List<PartnerAuctionVo> data) {
		this.data = data;
	}

	public static class PartnerAuctionVo {

		private Integer s360Weight;

		private String snatchTypeDesc;

		private String expireDate;

		private Integer baiduAntiLink;

		private Boolean isPremium;

		private Double freezeAmount;

		private Integer domainLen;

		private String shortName;

		private String productId;

		private Boolean icpStatus;

		private String seoAttributes;

		private String icpNumber;

		private Integer bookedNum;

		private Integer baiduIndex;

		private String domainType;

		private Integer sougouAntiLink;

		private Integer baiduWeight;

		private Double renewPrice;

		private String registrar;

		private String publishTime;

		private String auctionEndTime;

		private Double rmbPrice;

		private Integer sougouWeight;

		private String domainName;

		private String regDate;

		private String partnerTypes;

		private String endDate;

		private Integer weight;

		private Integer sougouIndex;

		private Integer baiduExLink;

		private String deliveryTime;

		private Long bookRemainingSeconds;

		private String snatchNo;

		private String suffix;

		private String domainId;

		private Long auctionRemainingSeconds;

		private Double price;

		private String extend;

		private String introduction;

		private String constitute;

		private String bookedPartners;

		private String bookEndTime;

		private String currencyType;

		private Boolean reserved;

		public Integer getS360Weight() {
			return this.s360Weight;
		}

		public void setS360Weight(Integer s360Weight) {
			this.s360Weight = s360Weight;
		}

		public String getSnatchTypeDesc() {
			return this.snatchTypeDesc;
		}

		public void setSnatchTypeDesc(String snatchTypeDesc) {
			this.snatchTypeDesc = snatchTypeDesc;
		}

		public String getExpireDate() {
			return this.expireDate;
		}

		public void setExpireDate(String expireDate) {
			this.expireDate = expireDate;
		}

		public Integer getBaiduAntiLink() {
			return this.baiduAntiLink;
		}

		public void setBaiduAntiLink(Integer baiduAntiLink) {
			this.baiduAntiLink = baiduAntiLink;
		}

		public Boolean getIsPremium() {
			return this.isPremium;
		}

		public void setIsPremium(Boolean isPremium) {
			this.isPremium = isPremium;
		}

		public Double getFreezeAmount() {
			return this.freezeAmount;
		}

		public void setFreezeAmount(Double freezeAmount) {
			this.freezeAmount = freezeAmount;
		}

		public Integer getDomainLen() {
			return this.domainLen;
		}

		public void setDomainLen(Integer domainLen) {
			this.domainLen = domainLen;
		}

		public String getShortName() {
			return this.shortName;
		}

		public void setShortName(String shortName) {
			this.shortName = shortName;
		}

		public String getProductId() {
			return this.productId;
		}

		public void setProductId(String productId) {
			this.productId = productId;
		}

		public Boolean getIcpStatus() {
			return this.icpStatus;
		}

		public void setIcpStatus(Boolean icpStatus) {
			this.icpStatus = icpStatus;
		}

		public String getSeoAttributes() {
			return this.seoAttributes;
		}

		public void setSeoAttributes(String seoAttributes) {
			this.seoAttributes = seoAttributes;
		}

		public String getIcpNumber() {
			return this.icpNumber;
		}

		public void setIcpNumber(String icpNumber) {
			this.icpNumber = icpNumber;
		}

		public Integer getBookedNum() {
			return this.bookedNum;
		}

		public void setBookedNum(Integer bookedNum) {
			this.bookedNum = bookedNum;
		}

		public Integer getBaiduIndex() {
			return this.baiduIndex;
		}

		public void setBaiduIndex(Integer baiduIndex) {
			this.baiduIndex = baiduIndex;
		}

		public String getDomainType() {
			return this.domainType;
		}

		public void setDomainType(String domainType) {
			this.domainType = domainType;
		}

		public Integer getSougouAntiLink() {
			return this.sougouAntiLink;
		}

		public void setSougouAntiLink(Integer sougouAntiLink) {
			this.sougouAntiLink = sougouAntiLink;
		}

		public Integer getBaiduWeight() {
			return this.baiduWeight;
		}

		public void setBaiduWeight(Integer baiduWeight) {
			this.baiduWeight = baiduWeight;
		}

		public Double getRenewPrice() {
			return this.renewPrice;
		}

		public void setRenewPrice(Double renewPrice) {
			this.renewPrice = renewPrice;
		}

		public String getRegistrar() {
			return this.registrar;
		}

		public void setRegistrar(String registrar) {
			this.registrar = registrar;
		}

		public String getPublishTime() {
			return this.publishTime;
		}

		public void setPublishTime(String publishTime) {
			this.publishTime = publishTime;
		}

		public String getAuctionEndTime() {
			return this.auctionEndTime;
		}

		public void setAuctionEndTime(String auctionEndTime) {
			this.auctionEndTime = auctionEndTime;
		}

		public Double getRmbPrice() {
			return this.rmbPrice;
		}

		public void setRmbPrice(Double rmbPrice) {
			this.rmbPrice = rmbPrice;
		}

		public Integer getSougouWeight() {
			return this.sougouWeight;
		}

		public void setSougouWeight(Integer sougouWeight) {
			this.sougouWeight = sougouWeight;
		}

		public String getDomainName() {
			return this.domainName;
		}

		public void setDomainName(String domainName) {
			this.domainName = domainName;
		}

		public String getRegDate() {
			return this.regDate;
		}

		public void setRegDate(String regDate) {
			this.regDate = regDate;
		}

		public String getPartnerTypes() {
			return this.partnerTypes;
		}

		public void setPartnerTypes(String partnerTypes) {
			this.partnerTypes = partnerTypes;
		}

		public String getEndDate() {
			return this.endDate;
		}

		public void setEndDate(String endDate) {
			this.endDate = endDate;
		}

		public Integer getWeight() {
			return this.weight;
		}

		public void setWeight(Integer weight) {
			this.weight = weight;
		}

		public Integer getSougouIndex() {
			return this.sougouIndex;
		}

		public void setSougouIndex(Integer sougouIndex) {
			this.sougouIndex = sougouIndex;
		}

		public Integer getBaiduExLink() {
			return this.baiduExLink;
		}

		public void setBaiduExLink(Integer baiduExLink) {
			this.baiduExLink = baiduExLink;
		}

		public String getDeliveryTime() {
			return this.deliveryTime;
		}

		public void setDeliveryTime(String deliveryTime) {
			this.deliveryTime = deliveryTime;
		}

		public Long getBookRemainingSeconds() {
			return this.bookRemainingSeconds;
		}

		public void setBookRemainingSeconds(Long bookRemainingSeconds) {
			this.bookRemainingSeconds = bookRemainingSeconds;
		}

		public String getSnatchNo() {
			return this.snatchNo;
		}

		public void setSnatchNo(String snatchNo) {
			this.snatchNo = snatchNo;
		}

		public String getSuffix() {
			return this.suffix;
		}

		public void setSuffix(String suffix) {
			this.suffix = suffix;
		}

		public String getDomainId() {
			return this.domainId;
		}

		public void setDomainId(String domainId) {
			this.domainId = domainId;
		}

		public Long getAuctionRemainingSeconds() {
			return this.auctionRemainingSeconds;
		}

		public void setAuctionRemainingSeconds(Long auctionRemainingSeconds) {
			this.auctionRemainingSeconds = auctionRemainingSeconds;
		}

		public Double getPrice() {
			return this.price;
		}

		public void setPrice(Double price) {
			this.price = price;
		}

		public String getExtend() {
			return this.extend;
		}

		public void setExtend(String extend) {
			this.extend = extend;
		}

		public String getIntroduction() {
			return this.introduction;
		}

		public void setIntroduction(String introduction) {
			this.introduction = introduction;
		}

		public String getConstitute() {
			return this.constitute;
		}

		public void setConstitute(String constitute) {
			this.constitute = constitute;
		}

		public String getBookedPartners() {
			return this.bookedPartners;
		}

		public void setBookedPartners(String bookedPartners) {
			this.bookedPartners = bookedPartners;
		}

		public String getBookEndTime() {
			return this.bookEndTime;
		}

		public void setBookEndTime(String bookEndTime) {
			this.bookEndTime = bookEndTime;
		}

		public String getCurrencyType() {
			return this.currencyType;
		}

		public void setCurrencyType(String currencyType) {
			this.currencyType = currencyType;
		}

		public Boolean getReserved() {
			return this.reserved;
		}

		public void setReserved(Boolean reserved) {
			this.reserved = reserved;
		}
	}

	@Override
	public QueryExportDomainExpireSnatchsResponse getInstance(UnmarshallerContext context) {
		return	QueryExportDomainExpireSnatchsResponseUnmarshaller.unmarshall(this, context);
	}

	@Override
	public boolean checkShowJsonItemName() {
		return false;
	}
}
