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

import com.aliyuncs.AcsResponse;
import com.aliyuncs.domain.transform.v20180208.QueryExportAuctionDetailResponseUnmarshaller;
import com.aliyuncs.transform.UnmarshallerContext;

/**
 * @author auto create
 * @version 
 */
public class QueryExportAuctionDetailResponse extends AcsResponse {

	private String auctionStatus;

	private Double currentPrice;

	private String requestId;

	private Double proxyPrice;

	private String buyerStatus;

	private Double increasePrice;

	private Double myPrice;

	private String bookEndTime;

	private String auctionEndTime;

	private String auctionId;

	private Double myProxyPrice;

	private Double othersMaxProxyPrice;

	public String getAuctionStatus() {
		return this.auctionStatus;
	}

	public void setAuctionStatus(String auctionStatus) {
		this.auctionStatus = auctionStatus;
	}

	public Double getCurrentPrice() {
		return this.currentPrice;
	}

	public void setCurrentPrice(Double currentPrice) {
		this.currentPrice = currentPrice;
	}

	public String getRequestId() {
		return this.requestId;
	}

	public void setRequestId(String requestId) {
		this.requestId = requestId;
	}

	public Double getProxyPrice() {
		return this.proxyPrice;
	}

	public void setProxyPrice(Double proxyPrice) {
		this.proxyPrice = proxyPrice;
	}

	public String getBuyerStatus() {
		return this.buyerStatus;
	}

	public void setBuyerStatus(String buyerStatus) {
		this.buyerStatus = buyerStatus;
	}

	public Double getIncreasePrice() {
		return this.increasePrice;
	}

	public void setIncreasePrice(Double increasePrice) {
		this.increasePrice = increasePrice;
	}

	public Double getMyPrice() {
		return this.myPrice;
	}

	public void setMyPrice(Double myPrice) {
		this.myPrice = myPrice;
	}

	public String getBookEndTime() {
		return this.bookEndTime;
	}

	public void setBookEndTime(String bookEndTime) {
		this.bookEndTime = bookEndTime;
	}

	public String getAuctionEndTime() {
		return this.auctionEndTime;
	}

	public void setAuctionEndTime(String auctionEndTime) {
		this.auctionEndTime = auctionEndTime;
	}

	public String getAuctionId() {
		return this.auctionId;
	}

	public void setAuctionId(String auctionId) {
		this.auctionId = auctionId;
	}

	public Double getMyProxyPrice() {
		return this.myProxyPrice;
	}

	public void setMyProxyPrice(Double myProxyPrice) {
		this.myProxyPrice = myProxyPrice;
	}

	public Double getOthersMaxProxyPrice() {
		return this.othersMaxProxyPrice;
	}

	public void setOthersMaxProxyPrice(Double othersMaxProxyPrice) {
		this.othersMaxProxyPrice = othersMaxProxyPrice;
	}

	@Override
	public QueryExportAuctionDetailResponse getInstance(UnmarshallerContext context) {
		return	QueryExportAuctionDetailResponseUnmarshaller.unmarshall(this, context);
	}

	@Override
	public boolean checkShowJsonItemName() {
		return false;
	}
}
