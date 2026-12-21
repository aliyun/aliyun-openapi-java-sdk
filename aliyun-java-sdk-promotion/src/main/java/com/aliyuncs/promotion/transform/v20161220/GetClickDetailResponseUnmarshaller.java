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

import com.aliyuncs.promotion.model.v20161220.GetClickDetailResponse;
import com.aliyuncs.transform.UnmarshallerContext;


public class GetClickDetailResponseUnmarshaller {

	public static GetClickDetailResponse unmarshall(GetClickDetailResponse getClickDetailResponse, UnmarshallerContext _ctx) {
		
		getClickDetailResponse.setMsg(_ctx.stringValue("GetClickDetailResponse.msg"));
		getClickDetailResponse.setClickUrl(_ctx.stringValue("GetClickDetailResponse.clickUrl"));
		getClickDetailResponse.setClickKey(_ctx.stringValue("GetClickDetailResponse.clickKey"));
		getClickDetailResponse.setCode(_ctx.stringValue("GetClickDetailResponse.code"));
		getClickDetailResponse.setEventName(_ctx.stringValue("GetClickDetailResponse.eventName"));
		getClickDetailResponse.setNiche(_ctx.stringValue("GetClickDetailResponse.niche"));
		getClickDetailResponse.setMediaType(_ctx.stringValue("GetClickDetailResponse.mediaType"));
		getClickDetailResponse.setMedia(_ctx.stringValue("GetClickDetailResponse.media"));
		getClickDetailResponse.setId(_ctx.integerValue("GetClickDetailResponse.id"));
		getClickDetailResponse.setClickType(_ctx.integerValue("GetClickDetailResponse.clickType"));
	 
	 	return getClickDetailResponse;
	}
}