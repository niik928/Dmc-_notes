=====================================================================
# Shared Memory SysCalls
 - shmget() syscall
    - Create the shared memory object.
    # shmid = shmget(shm_key, size, flags);
    - arg1: unique key for shared memory object
    - arg2: size of shared memory region (bytes)
    - arg3: to create shared memory -- IPC_CREAT | perm
    - perm --> octal number --> 0600 (rw- --- ---)
    - returns: shm id (index to shared memory table) on success

# shmctl() syscall
- To control shared memory object/region e.g. mark shm object for deletion, get info about shared memory.
 # ret = shmctl(shmid, IPC_RMID, NULL);
    - arg1: shared memory id to be deleted.
    - arg2: command = IPC_RMID to delete the shared memory object
    - arg3: for deletion third arg is not required.
    - This will mark shared memory object for destruction.
    - The shared memory object will be deleted when no processes are attached to it (nattach = 0)

# shmat() syscall
- Get the address of the shared memory region i.e. attach shm region to the current process.
    - Internally increments nattach count in shared memory object.
    # ptr = stmat(shmid, virt_addr, flags);
    - arg1: shared memory id of region to be attached to the process.
    - arg2: base virtual address in address space of the current process to be mapped to shared memory region.
      - NULL means use any available address.
    - arg3: flags (extra information/behaviour).
      - 0 means default behaviour.
    - returns pointer to the shared memory region on success. -1 is returned on failure.

# shmdt() syscall
- Release the shared memory pointer i.e. detach shm region from the current process.
    - Internally decrements nattach count in shared memory object.
    - If nattach count become zero and shared memory region is marked for deletion, delete the shared memory.
    - shmdt(ptr);
        - arg1: shared memory pointer to be detached.
  
=================================================================
#  Message Queue Syscalls
# msgget()
    - Create message queue object.
        - mqid = msgget(mq_key, flags);
        - arg1: unique key
        - arg2: IPC_CREAT | 0600 to create new message queue.
        - returns message queue id on success
        - 
# msgctl()
    - Get info about message queue or destroy message queue
        - msgctl(mqid, IPC_RMID, NULL) -- to destroy message queue
        - arg1: message queue id
        - arg2: commad = IPC_RMID to destroy message queue
        - arg3: NULL (not required while destroying message queue)
  
# msgsnd() - send message into que
    - Send message in the message queue.
        - ret = msgsnd(mqid, msg_addr, msg_size, flags)
        - arg1: message queue id
        - arg2: base address of message object
        - arg3: message body/payload size
        - arg4: flags (=0 for default behaviour)
        - returns 0 on success.
        - 
 # msgrcv() - receive message from que
    - Receive message from the message queue of given type.
        - ret = msgrcv(mqid, msg_addr, msg_size, msg_type, flags)
        - arg1: message queue id
        - arg2: base address of message object to collect message (out param)
        - arg3: message body/payload size
        - arg4: type of message to be received
        - arg5: flags (=0 for default behaviour)
        - returns number of bytes (body) received on success
=======================================================================


    