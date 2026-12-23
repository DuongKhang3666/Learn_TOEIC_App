// Full test 13 — Listening (Parts 1-4). TEST usage: never shown in practice.
// Part 1 — 6 photographs
@f13_p1_01 p=1 d=1 t=office u=TEST img=f13_p1_01.jpg
img: A man in a suit is sitting at a large desk with his hands resting on it. A computer monitor, a printer, and a telephone are on the desk, and a framed picture hangs on the wall.
? _ | listening.photo_action |
* A man is seated at a desk.
- A man is hanging a picture.
- A man is talking on the phone.
- A man is typing on a keyboard.
= Người đàn ông ngồi ở bàn, tay đặt trên bàn; không gọi điện, không gõ phím.
~ desk, monitor

@f13_p1_02 p=1 d=2 t=retail u=TEST img=f13_p1_02.jpg
img: A row of two-story buildings with shops on the ground floor lines a street. One shop has a red awning. A car is parked by the curb.
? _ | listening.photo_state | person_absent
* Some shops are located along a street.
- Some shoppers are standing in line.
- An awning is being installed.
- A road is being repaired.
= Dãy cửa hàng dọc con phố; không có người xếp hàng.
~ awning, storefront

@f13_p1_03 p=1 d=2 t=office u=TEST img=f13_p1_03.jpg
img: A small one-story building with light blue walls and many windows stands beside a concrete path. A flowering bush grows in front of it, and a mat lies at the door.
? _ | listening.photo_state | person_absent
* A path leads to a building's entrance.
- A gardener is trimming a bush.
- Some windows are being washed.
- A door has been left open.
= Lối đi dẫn đến cửa tòa nhà. Cửa đang đóng, không có người.
~ path, entrance

@f13_p1_04 p=1 d=3 t=transportation u=TEST img=f13_p1_04.jpg
img: A sign showing no pedestrians stands next to red-and-white tape across a city street. Workers in orange vests are working on the road in the distance.
? _ | listening.photo_state | wrong_state
* A street has been blocked off.
- Pedestrians are crossing the street.
- A sign is being taken down.
- Some workers are directing traffic.
= Đường bị chắn bằng băng rào; biển cấm người đi bộ.
~ block off, pedestrian

@f13_p1_05 p=1 d=3 t=travel u=TEST img=f13_p1_05.jpg
img: A long, narrow hotel hallway has patterned carpet and doors along both sides. Lights are on in the ceiling. No one is in the hallway.
? _ | listening.photo_state | person_absent
* A hallway is lined with doors.
- A guest is opening a door.
- A carpet is being vacuumed.
- Some lights are being replaced.
= Hành lang có các cửa hai bên. Không có người.
~ hallway, carpet

@f13_p1_06 p=1 d=4 t=general u=TEST img=f13_p1_06.jpg
img: A long wooden bench curves in a half circle on the grass in a park. Trees surround the lawn. No one is sitting on the bench.
? _ | listening.photo_state | person_absent
* A curved bench is unoccupied.
- People are resting on a bench.
- A bench is being painted.
- Some trees are being planted in a row.
= Ghế dài cong không có người ngồi.
~ curved, unoccupied

// Part 2 — 25 question-response items
@f13_p2_01 p=2 d=1 t=office u=TEST
> W CA: When is the deadline for the travel request forms?
? _ | listening.wh_question | wrong_wh
* The end of this week.
- To the head office.
- A round-trip ticket.
= Hỏi When → cuối tuần này.

@f13_p2_02 p=2 d=1 t=dining u=TEST
> M US: Who's in charge of ordering lunch for the workshop?
? _ | listening.wh_question | wrong_wh
* Petra said she'd handle it.
- Sandwiches and salads.
- At twelve thirty.
= Hỏi Who.

@f13_p2_03 p=2 d=1 t=travel u=TEST
> W UK: Where can I exchange some money?
? _ | listening.wh_question | wrong_wh
* There's a counter near Gate 12.
- About two hundred euros.
- I'd prefer cash.
= Hỏi Where.

@f13_p2_04 p=2 d=1 t=retail u=TEST
> M AU: Is this jacket on sale?
? _ | listening.yes_no |
* Yes, it's thirty percent off.
- It's a warm jacket.
- I sold it yesterday.
= Có, giảm 30%.

@f13_p2_05 p=2 d=2 t=hr u=TEST
> W US: How many people applied for the editor position?
? _ | listening.wh_question | wrong_wh
* Over sixty so far.
- Last Wednesday.
- In the newsroom.
= Hỏi How many.

@f13_p2_06 p=2 d=2 t=technology u=TEST
> M CA: Why is the website loading so slowly today?
? _ | listening.wh_question |
* The server is being upgraded.
- I'll load the truck.
- It's a new website.
= Lý do: máy chủ đang nâng cấp.

@f13_p2_07 p=2 d=2 t=events u=TEST
> W AU: Would you like to sit near the stage or at the back?
? _ | listening.choice |
* Near the stage, if possible.
- Yes, I'd love to.
- The show starts at eight.
= Chọn gần sân khấu.

@f13_p2_08 p=2 d=2 t=office u=TEST
> M UK: Can you show me how to use the new scanner?
? _ | listening.request |
* Sure, it's easier than the old one.
- I scanned it this morning.
- It's on the second shelf.
= Đồng ý hướng dẫn.

@f13_p2_09 p=2 d=2 t=finance u=TEST
> W CA: Has the client paid the invoice yet?
? _ | listening.yes_no |
* The payment came in this morning.
- I'll write the invoice now.
- A new client in Toronto.
= Tiền vừa vào sáng nay.

@f13_p2_10 p=2 d=2 t=transportation u=TEST
> M US: Which bus goes to the convention center?
? _ | listening.wh_question | wrong_wh
* Number fourteen.
- Every twenty minutes.
- Yes, I'm going there.
= Hỏi Which bus.

@f13_p2_11 p=2 d=3 t=management u=TEST
> W UK: I heard the Berlin office is hiring ten new engineers.
? _ | listening.statement |
* They must be expanding quickly.
- I've never been to Berlin.
- The engineer fixed it.
= Trần thuật → bình luận hợp lý.

@f13_p2_12 p=2 d=3 t=dining u=TEST
> M AU: Isn't this café usually open on Mondays?
? _ | listening.negative_question |
* They're closed for a private event.
- I'd like a latte, please.
- Every Monday morning.
= Câu hỏi phủ định → đóng cửa vì sự kiện riêng.

@f13_p2_13 p=2 d=3 t=retail u=TEST
> W US: Why don't you try the shoes in a half size bigger?
? _ | listening.suggestion |
* Good idea, these are a little tight.
- Because they were on sale.
- I bought two pairs.
= Đề nghị → đồng ý, giày hơi chật.

@f13_p2_14 p=2 d=3 t=office u=TEST
> M CA: How was the presentation to the board?
? _ | listening.wh_question |
* They asked a lot of good questions.
- It's on the top floor.
- I presented it last year.
= Hỏi diễn biến → hội đồng hỏi nhiều.

@f13_p2_15 p=2 d=3 t=shipping u=TEST
> W AU: The package was delivered to the wrong address.
? _ | listening.statement |
* I'll contact the courier right away.
- The address is on the form.
- It weighs about two kilos.
= Trần thuật → giải pháp.

@f13_p2_16 p=2 d=3 t=hr u=TEST
> M UK: Do you know when the training schedule will be posted?
? _ | listening.indirect_question |
* Probably by Thursday.
- The training was useful.
- I posted the letter.
= Câu hỏi gián tiếp → khoảng thứ Năm.

@f13_p2_17 p=2 d=3 t=housing u=TEST
> W CA: Where should I park when I visit the apartment?
? _ | listening.wh_question |
* There are visitor spaces behind the building.
- It's a two-bedroom.
- Around three o'clock.
= Hỏi Where.

@f13_p2_18 p=2 d=4 t=marketing u=TEST
> M US: You've finished the customer survey report, haven't you?
? _ | listening.tag_question |
* I'm just adding the charts.
- The customers were happy.
- Yes, I'd like a report.
= Câu hỏi đuôi → sắp xong.

@f13_p2_19 p=2 d=4 t=office u=TEST
> W UK: Would you mind turning down the radio a little?
? _ | listening.request |
* Not at all. Is this better?
- It's my favorite station.
- I'll turn left at the corner.
= "Would you mind" → "Not at all" = đồng ý làm. C bẫy turn.

@f13_p2_20 p=2 d=4 t=travel u=TEST
> M AU: Who should I speak to about a late checkout?
? _ | listening.wh_question |
* The front desk can arrange that.
- It's at eleven o'clock.
- I'll check out tomorrow.
= Trả lời gián tiếp: lễ tân sắp xếp.

@f13_p2_21 p=2 d=4 t=technology u=TEST
> W US: Is the new software easier to use than the old version?
? _ | listening.yes_no |
* I haven't had a chance to try it.
- Yes, the old version.
- It costs about the same.
= Chưa dùng thử.

@f13_p2_22 p=2 d=4 t=events u=TEST
> M CA: Should we send the invitations by mail or e-mail?
? _ | listening.choice |
* E-mail is faster and cheaper.
- Yes, send them today.
- About two hundred guests.
= Chọn e-mail.

@f13_p2_23 p=2 d=4 t=manufacturing u=TEST
> W AU: Why has production slowed down this month?
? _ | listening.wh_question |
* We're waiting for some parts.
- At the factory in Ohio.
- It slowed down the traffic.
= Đang chờ linh kiện.

@f13_p2_24 p=2 d=5 t=finance u=TEST
> M UK: Aren't we supposed to receive the budget figures today?
? _ | listening.negative_question |
* The accounting team needs one more day.
- Yes, the budget is large.
- I received a gift.
= Câu hỏi phủ định → cần thêm một ngày.

@f13_p2_25 p=2 d=5 t=retail u=TEST
> W CA: How much would it cost to repair this vacuum cleaner?
? _ | listening.wh_question |
* It might be cheaper to buy a new one.
- I cleaned it yesterday.
- About two weeks.
= Trả lời gián tiếp: mua mới có khi rẻ hơn.

// Part 3 — 13 conversations (2 three-speaker, graphics at 11-13)
@f13_p3_01 p=3 d=2 t=retail u=TEST
> M US: Excuse me, I bought this blender here on Saturday, but it makes a loud noise when I turn it on.
> W AU: Oh, I'm sorry. Do you have the box and the receipt?
> M US: I have the receipt, but I threw the box away.
> W AU: That's all right. Since it's within fourteen days, I can give you a new one right now.
? What is the problem with the blender? | listening.problem |
* It is noisy.
- It is too small.
- It does not turn on.
- It is missing a part.
= Kêu to khi bật.
? What does the man say he no longer has? | listening.detail |
* The packaging
- The receipt
- The instructions
- A warranty card
= Đã vứt hộp.
? What will the woman do? | listening.next_action |
* Replace the item
- Refund the money
- Repair the blender
- Call the manufacturer
= Đổi máy mới ngay.
~ blender, receipt

@f13_p3_02 p=3 d=2 t=office u=TEST
> W CA: Hi, Brian. Do you have a moment? I'm having trouble with the expense software.
> M UK: Sure. What's the problem?
> W CA: It won't let me attach my hotel receipt. I keep getting an error message.
> M UK: The file might be too big. Try taking a photo with lower resolution or saving it as a PDF.
? What is the woman having trouble with? | listening.problem |
* Uploading a document
- Booking a hotel
- Logging in to a computer
- Printing a receipt
= Không đính kèm được hóa đơn khách sạn.
? What does the man think the problem is? | listening.reason |
* A file is too large.
- The software is outdated.
- The receipt is unclear.
- The network is slow.
= "The file might be too big."
? What does the man suggest? | listening.suggestion |
* Changing a file format
- Calling the hotel
- Restarting the computer
- Asking a manager
= Lưu dưới dạng PDF hoặc giảm độ phân giải.
~ attach, resolution

@f13_p3_03 p=3 d=3 t=events u=TEST
> W US: Thanks for meeting, Ken and Sofia. The charity run is three weeks away, and we still need more volunteers.
> M AU: How many do we have so far?
> W US: Thirty-five. We need at least fifty to staff the water stations.
> W UK: I can post a request on the community Web site. Lots of local students look there for volunteer hours.
> M AU: And I'll ask the running club. Some members may want to help instead of running.
? What event are the speakers planning? | listening.main_idea |
* A charity race
- A job fair
- A school concert
- A cooking contest
= Giải chạy từ thiện.
? What problem does the first woman mention? | listening.problem |
* There are not enough volunteers.
- The event has been postponed.
- Water stations are too expensive.
- The route is too long.
= Mới có 35, cần ít nhất 50.
? What does Sofia offer to do? | listening.offer |
* Post a notice online
- Contact a running club
- Set up water stations
- Call local schools
= Đăng yêu cầu trên trang cộng đồng.
~ volunteer, water station

@f13_p3_04 p=3 d=3 t=travel u=TEST
> M CA: Good morning. I'd like to check in. My name's Arjun Patel.
> W US: Welcome, Mr. Patel. I see you've booked a standard room for three nights.
> M CA: That's right. Is it possible to get a room on a higher floor? The street noise kept me awake last time.
> W US: Let me see... Yes, there's one on the twelfth floor, facing the garden. I'll give you that one.
? Where most likely are the speakers? | listening.location |
* At a hotel
- At an airport
- At a restaurant
- At a train station
= Nhận phòng.
? Why does the man want a different room? | listening.reason |
* He wants a quieter room.
- He needs more space.
- He wants a view of the street.
- He is traveling with family.
= Lần trước bị tiếng ồn đường phố.
? What does the woman say about the room on the twelfth floor? | listening.detail |
* It faces a garden.
- It costs more.
- It has two beds.
- It is not ready yet.
= Hướng ra vườn.
~ check in, facing

@f13_p3_05 p=3 d=3 t=hr u=TEST
> W AU: Martin, do you have a minute to talk about the internship program?
> M US: Of course.
> W AU: Last summer we had four interns, but the marketing department wants two more this year.
> M US: That's fine with me, as long as we have enough desks for them.
> W AU: I'll check with facilities. And I'll update the job posting this afternoon.
? What are the speakers discussing? | listening.main_idea |
* An internship program
- A marketing campaign
- An office move
- A training course
= Chương trình thực tập.
? What does the man mention as a concern? | listening.problem |
* Having enough work space
- Finding qualified students
- Paying interns
- Training new staff
= Đủ bàn làm việc.
? What will the woman do this afternoon? | listening.next_action |
* Revise a job advertisement
- Interview some interns
- Buy some desks
- Meet with the marketing team
= Cập nhật tin tuyển dụng.
~ intern, facilities

@f13_p3_06 p=3 d=3 t=manufacturing u=TEST
> M UK: Hi, Nadia. I just looked at the inspection report for the new packaging line.
> W CA: How did it go?
> M UK: It passed, but the inspector said the emergency stop button is too hard to reach.
> W CA: Hmm. The supplier is coming on Friday to finish the setup.
> M UK: Then let's ask them to move it.
? What did the man just review? | listening.detail |
* An inspection report
- A sales report
- A supplier contract
- A safety video
= Báo cáo kiểm tra dây chuyền.
? What problem did the inspector find? | listening.problem |
* A button is in a difficult position.
- A machine is too loud.
- Some boxes are damaged.
- A worker was not trained.
= Nút dừng khẩn cấp khó với tới.
? Why does the woman say, "The supplier is coming on Friday to finish the setup"? | listening.implied_meaning | d=5
* To suggest that the problem can be fixed then
- To complain about a delay
- To cancel a meeting
- To explain why the line is closed
= Gợi ý nhờ nhà cung cấp sửa khi đến.
~ inspection, emergency stop

@f13_p3_07 p=3 d=3 t=media u=TEST
> W UK: Hi, Tom. The magazine's photographer just called. She's sick and can't do the photo shoot at the bakery tomorrow.
> M CA: Oh no. The article goes to print on Monday.
> W UK: I know. I've asked Daniel, but he's covering the city council meeting.
> M CA: What about the freelancer we used for the restaurant feature? She did a great job.
> W UK: Good idea. I'll call her now.
? What problem does the woman mention? | listening.problem |
* A photographer is unavailable.
- A bakery has closed.
- An article contains errors.
- A meeting was canceled.
= Nhiếp ảnh gia bị ốm.
? Why is Daniel unable to help? | listening.reason |
* He has another assignment.
- He is on vacation.
- He is sick.
- He does not have a camera.
= Đi đưa tin họp hội đồng thành phố.
? What does the man suggest? | listening.suggestion |
* Hiring a freelance photographer
- Changing the publication date
- Using old photos
- Canceling the article
= Thuê lại người làm tự do.
~ photo shoot, freelancer

@f13_p3_08 p=3 d=3 t=finance u=TEST
> M AU: Hello, I'd like to open a business account for my bakery.
> W US: Certainly. Do you already have a personal account with us?
> M AU: Yes, I do.
> W US: That makes it easier. I'll just need your business license and your tax number.
> M AU: I have the license here, but I'll have to bring the tax number tomorrow.
? What does the man want to do? | listening.purpose |
* Open an account
- Apply for a loan
- Pay a bill
- Close his business
= Mở tài khoản doanh nghiệp.
? What does the woman ask for? | listening.request |
* Some business documents
- A deposit
- A letter of reference
- His home address
= Giấy phép kinh doanh và mã số thuế.
? What will the man do tomorrow? | listening.next_action |
* Bring some information
- Open his bakery
- Meet with an accountant
- Sign a contract
= Mang mã số thuế đến.
~ business account, tax number

@f13_p3_09 p=3 d=4 t=dining u=TEST
> W CA: Hi, Luis. The new menu is printed, but I just noticed the price of the salmon is wrong.
> M US: Oh no. How many menus did we print?
> W CA: Two hundred.
> M US: Well, we open in an hour. We can't reprint them now.
> W CA: I could print small stickers with the correct price and put them over it.
> M US: That would work for today. We'll order new menus next week.
? What problem does the woman mention? | listening.problem |
* A price is incorrect.
- A dish is sold out.
- The menus are late.
- The printer is broken.
= Giá món cá hồi sai.
? What does the man imply when he says, "we open in an hour"? | listening.implied_meaning | d=5
* There is not enough time to reprint the menus.
- The staff should arrive early.
- The salmon will be delivered soon.
- He wants to change the opening time.
= Không đủ thời gian in lại.
? What does the woman offer to do? | listening.offer |
* Cover an error with stickers
- Call the printing company
- Remove a dish from the menu
- Tell customers the right price
= Dán nhãn giá đúng lên.
~ reprint, sticker

@f13_p3_10 p=3 d=4 t=technology u=TEST
> M UK: Hi, Priya and Alan. Our customers say the mobile app keeps logging them out.
> W AU: We've had over a hundred complaints since Tuesday's update.
> M CA: I think the update changed the security settings. I can test it on a few phones this morning.
> M UK: Good. If you find the cause, can we release a fix by Friday?
> M CA: Should be possible.
> W AU: I'll post a message on our support page so customers know we're working on it.
? What problem are the speakers discussing? | listening.problem |
* An app is not working properly.
- A website was hacked.
- Some phones are out of stock.
- A customer was overcharged.
= Ứng dụng tự đăng xuất.
? When did the problem start? | listening.detail |
* After an update
- After a power outage
- At the start of the month
- During a sale
= Từ bản cập nhật hôm thứ Ba.
? What will Priya do? | listening.next_action |
* Inform customers online
- Test the app on phones
- Change security settings
- Call the developers
= Đăng thông báo trên trang hỗ trợ.
~ log out, release

@f13_p3_11 p=3 d=4 t=events u=TEST
g: Conference Schedule — Day 1
g| Time | Session
g| 9:00 | Opening remarks
g| 10:00 | Supply chain trends
g| 11:30 | Customer data and privacy
g| 2:00 | Leadership panel
> W US: Are you going to the session on supply chains this morning?
> M AU: I wanted to, but my flight lands at nine thirty. I won't get to the hotel until ten thirty.
> W US: That's too bad. Well, the session right after that one is about customer data. You'd like that.
> M AU: True. I'll go to that one. Can you take notes for me at the earlier session?
? Look at the graphic. Which session will the man attend first? | listening.graphic | d=4
* Customer data and privacy
- Opening remarks
- Supply chain trends
- Leadership panel
= Đến khách sạn 10:30 → phiên kế tiếp lúc 11:30.
? Why will the man arrive late? | listening.reason |
* His flight lands in the morning.
- He has a client meeting.
- His hotel is far away.
- He missed his train.
= Máy bay hạ cánh 9:30.
? What does the man ask the woman to do? | listening.request |
* Take notes for him
- Book a hotel room
- Pick him up at the airport
- Save him a seat
= Ghi chép giúp.
~ session, privacy

@f13_p3_12 p=3 d=4 t=retail u=TEST
g: Phone Plans
g| Plan | Data | Monthly price
g| Basic | 5 GB | $25
g| Plus | 15 GB | $35
g| Max | 30 GB | $50
g| Unlimited | No limit | $65
> M CA: Hi, I'd like to change my phone plan. I'm using a lot more data now that I'm working from home.
> W UK: How much data do you use each month?
> M CA: Around twenty gigabytes. But I don't want to pay more than fifty dollars.
> W UK: Then this plan is right for you. And if you sign up today, your first month is half price.
? Why does the man want to change his plan? | listening.reason |
* He uses more data than before.
- He is moving abroad.
- He wants a new phone.
- His bill was incorrect.
= Làm việc tại nhà nên dùng nhiều dữ liệu hơn.
? Look at the graphic. Which plan will the man most likely choose? | listening.graphic | d=4
* Max
- Basic
- Plus
- Unlimited
= Cần khoảng 20 GB, không quá 50 đô → Max.
? What does the woman say about signing up today? | listening.detail |
* The first month costs less.
- A free phone is included.
- Data is doubled.
- There is no contract.
= Tháng đầu giảm nửa giá.
~ data, plan

@f13_p3_13 p=3 d=5 t=office u=TEST
g: Office Floor Plan
g| Room | Location
g| Room 201 | Next to the elevator
g| Room 202 | Across from the kitchen
g| Room 203 | Beside the stairs
g| Room 204 | At the end of the hall
> W AU: Hi, Greg. I'm moving to the second floor next week. Do you know which office is mine?
> M US: Yes, it's the one at the end of the hall. It's very quiet.
> W AU: Great. I need quiet for writing reports. Will the movers take my desk too?
> M US: No, the new office already has furniture. Just pack your files and personal items in the boxes I'll bring tomorrow.
? Look at the graphic. Which room will the woman move into? | listening.graphic | d=4
* Room 204
- Room 201
- Room 202
- Room 203
= "the one at the end of the hall" → 204.
? Why does the woman like the new office? | listening.reason |
* It is quiet.
- It is large.
- It is near the kitchen.
- It has a window.
= Cần yên tĩnh để viết báo cáo.
? What will the man bring tomorrow? | listening.next_action |
* Some boxes
- A desk
- A key
- Some files
= Mang thùng giấy đến.
~ floor plan, movers

// Part 4 — 10 talks (implied meaning in talks 1-8, graphics at 9-10)
@f13_p4_01 p=4 d=2 t=retail u=TEST
> W US: Good morning, shoppers, and welcome to Freshway Market. Today only, all bakery items are buy one, get one free. Our bakers start early, so the bread is still warm. Also, don't forget to visit the cooking demonstration in aisle five at eleven o'clock, where Chef Ramon will show you how to make an easy pasta dish using ingredients from our store.
? Where is the announcement being made? | listening.location |
* In a supermarket
- In a restaurant
- At a cooking school
- At a bakery factory
= Freshway Market.
? What special offer is mentioned? | listening.detail |
* Two bakery items for the price of one
- Half-price pasta
- Free cooking classes
- A discount for members
= Mua một tặng một.
? What will happen at eleven o'clock? | listening.detail |
* A cooking demonstration
- A store opening
- A bread delivery
- A prize drawing
= Trình diễn nấu ăn.
~ demonstration, aisle

@f13_p4_02 p=4 d=3 t=office u=TEST
> M AU: Hi, this is Raymond from Building Management. I'm calling about the heating in your office suite. We've ordered the replacement part for the system, and it should arrive by Thursday. Until then, we've placed two portable heaters in your break room. Feel free to move them where you need them. Now, I know it's been cold all week. I'll call again once the repair is scheduled.
? What is the purpose of the call? | listening.purpose |
* To give an update on a repair
- To schedule an inspection
- To request a payment
- To announce a new tenant
= Cập nhật sửa hệ thống sưởi.
? What has the speaker provided? | listening.detail |
* Some heaters
- A new thermostat
- Extra blankets
- A spare key
= Hai máy sưởi di động.
? Why does the speaker say, "I know it's been cold all week"? | listening.implied_meaning | d=5
* To show that he understands the listener's situation
- To explain why a part is late
- To suggest working from home
- To complain about the weather
= Thể hiện sự thông cảm.
~ portable heater, suite

@f13_p4_03 p=4 d=3 t=travel u=TEST
> W UK: Attention, passengers on Flight 627 to Lisbon. Due to strong winds, this flight has been delayed by approximately one hour. The new departure time is 3:45 P.M. Passengers with connecting flights in Lisbon should speak to an agent at the service desk near Gate 18. We apologize for the delay, and we'll provide meal vouchers at the gate in a few minutes.
? What has caused the delay? | listening.reason |
* The weather
- A mechanical problem
- A late crew
- Heavy traffic
= Gió mạnh.
? What should passengers with connecting flights do? | listening.request |
* Talk to an agent
- Board the plane first
- Change gates
- Call the airline
= Nói chuyện với nhân viên ở quầy dịch vụ.
? What will passengers receive soon? | listening.detail |
* Meal vouchers
- New tickets
- Free drinks on board
- Hotel rooms
= Phiếu ăn.
~ connecting flight, voucher

@f13_p4_04 p=4 d=3 t=media u=TEST
> M US: You're listening to Morning Business on Radio 104. Today, we'll be talking about electric scooters, which have become very popular in cities around the country. My guest is Elena Ruiz, the founder of Zip Scooters, a company that rents scooters in fifteen cities. She'll tell us how the company started and where it's going next. But first, a message from our sponsor.
? What is the topic of today's program? | listening.main_idea |
* Electric scooters
- Public transportation
- City planning
- Car rentals
= Xe điện scooter.
? Who is Elena Ruiz? | listening.detail |
* A company founder
- A city official
- A radio host
- A sponsor
= Nhà sáng lập Zip Scooters.
? What will listeners hear next? | listening.next_action |
* An advertisement
- An interview
- A news report
- A song
= "a message from our sponsor".
~ founder, sponsor

@f13_p4_05 p=4 d=3 t=hr u=TEST
> W CA: Good afternoon, everyone. As you know, our company is moving to a new performance review system next month. Instead of one review per year, you'll meet with your manager every three months. This will give you more regular feedback. There will be a training session for managers on the twentieth. I know some of you have concerns. Our HR team holds open office hours on Wednesdays.
? What is the speaker mainly discussing? | listening.main_idea |
* A change in a review process
- A new office location
- A holiday schedule
- A hiring plan
= Hệ thống đánh giá mới.
? How often will employees meet with their managers? | listening.detail |
* Every three months
- Once a year
- Every month
- Every week
= Mỗi ba tháng.
? Why does the speaker say, "Our HR team holds open office hours on Wednesdays"? | listening.implied_meaning | d=5
* To let listeners know where to ask questions
- To announce new working hours
- To explain a schedule change
- To invite listeners to apply for a job
= Có thắc mắc thì đến gặp HR.
~ performance review, feedback

@f13_p4_06 p=4 d=3 t=events u=TEST
> M UK: Welcome to the opening night of the Brookside Film Festival. I'm Oscar Lund, the festival director. This year, we'll be showing forty films from twelve countries over six days. Tonight's film, The Quiet Harbor, was made right here in Brookside. After the screening, the director will answer questions from the audience. Please turn off your phones before the film begins.
? Who is the speaker? | listening.speaker |
* A festival director
- A film director
- An actor
- A theater owner
= Giám đốc liên hoan phim.
? What is mentioned about tonight's film? | listening.detail |
* It was made locally.
- It is a comedy.
- It won an award.
- It is the longest film.
= Quay tại Brookside.
? What will happen after the film? | listening.next_action |
* A question-and-answer session
- A party
- An awards ceremony
- A second film
= Đạo diễn trả lời câu hỏi.
~ screening, audience

@f13_p4_07 p=4 d=4 t=manufacturing u=TEST
> W AU: Good morning, team. Before we start the shift, a quick reminder about safety. Last week, two workers were not wearing gloves while handling sharp metal parts. Gloves are required at all stations on this floor, no exceptions. We also have new gloves in the supply room that are lighter and more comfortable. Please try them and let me know what you think. Now, let's look at today's production targets.
? Who most likely are the listeners? | listening.listener |
* Factory workers
- Office managers
- Safety inspectors
- Store clerks
= Ca làm việc, xử lý linh kiện kim loại.
? What problem does the speaker mention? | listening.problem |
* Some workers did not wear protective equipment.
- Some parts were damaged.
- The supply room was locked.
- A machine stopped working.
= Hai công nhân không đeo găng tay.
? What are listeners asked to do? | listening.request |
* Give feedback on some gloves
- Clean their stations
- Attend a safety class
- Work an extra shift
= Dùng thử găng mới và góp ý.
~ shift, production target

@f13_p4_08 p=4 d=4 t=housing u=TEST
> M CA: Hi, Ms. Larsen. This is Phil from Greenway Property Management. I'm calling about your lease, which ends on August 31. We'd love for you to stay, and we can offer you a new one-year lease at the same rent. Many tenants in your building have already renewed. Please let us know your decision by July 15. If you choose to renew, we'll also repaint your living room at no charge.
? Why is the speaker calling? | listening.purpose |
* To discuss renewing a lease
- To collect a late payment
- To schedule a repair
- To announce a rent increase
= Gia hạn hợp đồng thuê.
? Why does the speaker say, "Many tenants in your building have already renewed"? | listening.implied_meaning | d=5
* To encourage the listener to make a decision
- To explain why the building is full
- To announce a new policy
- To complain about other tenants
= Khuyến khích bà Larsen gia hạn.
? What will be offered if the listener renews? | listening.detail |
* Free painting
- A lower rent
- A parking space
- New furniture
= Sơn lại phòng khách miễn phí.
~ lease, tenant

@f13_p4_09 p=4 d=4 t=transportation u=TEST
g: Shuttle Stops
g| Stop | Time
g| Hotel lobby | 7:30 A.M.
g| Central Station | 7:45 A.M.
g| Museum | 8:00 A.M.
g| Convention Center | 8:15 A.M.
> W US: Good evening, conference attendees. A quick note about tomorrow's shuttle. Because of a parade downtown, the shuttle will not stop at the museum. All other stops will be the same. If you were planning to board there, please walk to Central Station, which is about ten minutes away. Also, shuttles will run every thirty minutes after the first one.
? Why is there a change to the shuttle route? | listening.reason |
* Because of a parade
- Because of road repairs
- Because of bad weather
- Because a bus broke down
= Có diễu hành.
? Look at the graphic. What time is the stop that will be skipped? | listening.graphic | d=4
* 8:00 A.M.
- 7:30 A.M.
- 7:45 A.M.
- 8:15 A.M.
= Bỏ trạm Museum → 8:00.
? How often will the shuttles run? | listening.detail |
* Every thirty minutes
- Every fifteen minutes
- Every hour
- Every ten minutes
= 30 phút một chuyến.
~ shuttle, parade

@f13_p4_10 p=4 d=5 t=retail u=TEST
g: Monthly Sales by Product
g| Product | Units sold
g| Desk lamps | 820
g| Wall clocks | 540
g| Picture frames | 1,300
g| Candles | 960
> M AU: Let's look at last month's sales numbers. As you can see, picture frames were our best seller again. But I want to focus on the product that sold the fewest units. I think it's because it's displayed at the back of the store, where customers don't see it. So, starting next week, we'll move it near the entrance. Sandra, could you arrange that with the stock team?
? What is the speaker mainly discussing? | listening.main_idea |
* Sales results
- Staff schedules
- A new store location
- Customer complaints
= Doanh số tháng trước.
? Look at the graphic. Which product will be moved? | listening.graphic | d=4
* Wall clocks
- Desk lamps
- Picture frames
- Candles
= Bán ít nhất → đồng hồ treo tường (540).
? What is Sandra asked to do? | listening.request |
* Organize a display change
- Order more stock
- Count the products
- Lower some prices
= Phối hợp đổi chỗ trưng bày.
~ best seller, entrance
