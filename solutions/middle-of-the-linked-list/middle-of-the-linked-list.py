# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class Solution:
    def middleNode(self, head: ListNode | None) -> ListNode | None:
        l = []
        temp = head
        while(temp):
            l.append(temp.val)
            temp = temp.next
        mid = len(l)//2
        temp = head
        pos = 0
        while(pos!=mid):
            temp = temp.next
            pos+=1
        return temp
            
            

        