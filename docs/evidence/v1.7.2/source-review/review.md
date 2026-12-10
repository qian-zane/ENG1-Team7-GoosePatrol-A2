# Source inheritance review

The original A1 baseline is preserved under the a1-baseline tag.
The accompanying CSV identifies new, modified and unchanged Java
production files relative to that baseline.

File-level A2 annotations identify the scope of inherited development.
They do not establish individual authorship or imply that every line
in a modified file was written during A2.

Individual contributions must be supported by actual Git history.

Legacy event classes and input methods are retained pending a
call-path review. Existing test coverage is not evidence that
every legacy class is reachable during normal gameplay.

A potential timer/statistics boundary inconsistency requires
verification of the round-result construction path.

This review does not change gameplay behaviour.
