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

package com.aliyuncs.promotion.transform.v20161220;

import com.aliyuncs.promotion.model.v20161220.GetPromotionClickDetailResponse;
import com.aliyuncs.transform.UnmarshallerContext;


public class GetPromotionClickDetailResponseUnmarshaller {

	public static GetPromotionClickDetailResponse unmarshall(GetPromotionClickDetailResponse getPromotionClickDetailResponse, UnmarshallerContext _ctx) {
		
		getPromotionClickDetailResponse.setMsg(_ctx.stringValue("GetPromotionClickDetailResponse.msg"));
		getPromotionClickDetailResponse.setClickUrl(_ctx.stringValue("GetPromotionClickDetailResponse.clickUrl"));
		getPromotionClickDetailResponse.setClickKey(_ctx.integerValue("GetPromotionClickDetailResponse.clickKey"));
		getPromotionClickDetailResponse.setCode(_ctx.stringValue("GetPromotionClickDetailResponse.code"));
		getPromotionClickDetailResponse.setEventName(_ctx.stringValue("GetPromotionClickDetailResponse.eventName"));
		getPromotionClickDetailResponse.setNiche(_ctx.stringValue("GetPromotionClickDetailResponse.niche"));
		getPromotionClickDetailResponse.setMediaType(_ctx.stringValue("GetPromotionClickDetailResponse.mediaType"));
		getPromotionClickDetailResponse.setMedia(_ctx.stringValue("GetPromotionClickDetailResponse.media"));
		getPromotionClickDetailResponse.setId(_ctx.integerValue("GetPromotionClickDetailResponse.id"));
		getPromotionClickDetailResponse.setClickType(_ctx.integerValue("GetPromotionClickDetailResponse.clickType"));
	 
	 	return getPromotionClickDetailResponse;
	}
}