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

package com.aliyuncs.domain.transform.v20180208;

import com.aliyuncs.domain.model.v20180208.QueryExportAuctionDetailResponse;
import com.aliyuncs.transform.UnmarshallerContext;


public class QueryExportAuctionDetailResponseUnmarshaller {

	public static QueryExportAuctionDetailResponse unmarshall(QueryExportAuctionDetailResponse queryExportAuctionDetailResponse, UnmarshallerContext _ctx) {
		
		queryExportAuctionDetailResponse.setRequestId(_ctx.stringValue("QueryExportAuctionDetailResponse.RequestId"));
		queryExportAuctionDetailResponse.setAuctionStatus(_ctx.stringValue("QueryExportAuctionDetailResponse.AuctionStatus"));
		queryExportAuctionDetailResponse.setCurrentPrice(_ctx.doubleValue("QueryExportAuctionDetailResponse.CurrentPrice"));
		queryExportAuctionDetailResponse.setProxyPrice(_ctx.doubleValue("QueryExportAuctionDetailResponse.ProxyPrice"));
		queryExportAuctionDetailResponse.setBuyerStatus(_ctx.stringValue("QueryExportAuctionDetailResponse.BuyerStatus"));
		queryExportAuctionDetailResponse.setIncreasePrice(_ctx.doubleValue("QueryExportAuctionDetailResponse.IncreasePrice"));
		queryExportAuctionDetailResponse.setMyPrice(_ctx.doubleValue("QueryExportAuctionDetailResponse.MyPrice"));
		queryExportAuctionDetailResponse.setBookEndTime(_ctx.stringValue("QueryExportAuctionDetailResponse.BookEndTime"));
		queryExportAuctionDetailResponse.setAuctionEndTime(_ctx.stringValue("QueryExportAuctionDetailResponse.AuctionEndTime"));
		queryExportAuctionDetailResponse.setAuctionId(_ctx.stringValue("QueryExportAuctionDetailResponse.AuctionId"));
		queryExportAuctionDetailResponse.setMyProxyPrice(_ctx.doubleValue("QueryExportAuctionDetailResponse.MyProxyPrice"));
		queryExportAuctionDetailResponse.setOthersMaxProxyPrice(_ctx.doubleValue("QueryExportAuctionDetailResponse.OthersMaxProxyPrice"));
	 
	 	return queryExportAuctionDetailResponse;
	}
}